package lab10.equipment;


public interface EquipmentFactory {
    String factionName();
    Weapon createWeapon();
    Armor createArmor();
    Mount createMount();
}
