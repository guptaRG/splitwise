package repository.inmemory;

import entity.UserBalanceEntity;
import entity.UserEntity;
import exception.DuplicateEntriesException;

import java.util.*;

public class UserBalanceRepository extends AbstractInMemoryRepository<UserBalanceEntity> {
    private final Map<UserEntity, Map<UserEntity, UserBalanceEntity>> debtorCreditorMap;
    private final Map<UserEntity, List<UserBalanceEntity>> creditorMap;

    public UserBalanceRepository() {
        super();
        this.debtorCreditorMap = new HashMap<>();
        this.creditorMap = new HashMap<>();
    }

    @Override
    public UserBalanceEntity save(UserBalanceEntity userBalanceEntity) {
        if (debtorCreditorMap.containsKey(userBalanceEntity.getDebtor()) &&
                debtorCreditorMap.get(userBalanceEntity.getDebtor()).containsKey(userBalanceEntity.getCreditor())) {
            throw new DuplicateEntriesException(UserBalanceEntity.class);
        }
        debtorCreditorMap.putIfAbsent(userBalanceEntity.getDebtor(), new HashMap<>());
        debtorCreditorMap.get(userBalanceEntity.getDebtor()).put(userBalanceEntity.getCreditor(), userBalanceEntity);

        creditorMap.putIfAbsent(userBalanceEntity.getCreditor(), new ArrayList<>());
        creditorMap.get(userBalanceEntity.getCreditor()).add(userBalanceEntity);
        return super.save(userBalanceEntity);
    }

    public Optional<UserBalanceEntity> getByDebtorCreditor(UserEntity debtor, UserEntity creditor) {
        UserBalanceEntity ub = debtorCreditorMap.getOrDefault(debtor, new HashMap<>()).get(creditor);
        if (Objects.isNull(ub)) {
            return Optional.empty();
        }
        return Optional.of(ub);
    }

    public List<UserBalanceEntity> getByDebtor(UserEntity debtor) {
        return new ArrayList<>(debtorCreditorMap.getOrDefault(debtor, new HashMap<>()).values());
    }

    public List<UserBalanceEntity> getByCreditor(UserEntity creditor) {
        return creditorMap.getOrDefault(creditor, new ArrayList<>());
    }
}
