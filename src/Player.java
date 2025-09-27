public class Player extends Entity implements Damageable , Attackable, Movable{
    //private String name;
    private int HP;
    private int attack;
    private int money;
    private int stamina;
    private int level;
    private int XP;
    private final String type;
    private Vector2 playerPosition;
    private boolean isMoveStarted = false;

    public Player(int HP, int attack, String name, int money, int stamina, int level , String type, int XP, Vector2 position) {
        super(name,position);  // Entity constructor çağrısı
        this.HP = HP;
        this.attack = attack;
        this.money = money;
        this.stamina = stamina;
        this.level = level;
        this.type = type;
        this.XP = XP;
        this.playerPosition = position;
    }

    @Override
    public int getHP() {
        return HP;
    }

    @Override
    public int getAttack() {
        return attack;
    }

    @Override
    public void interact() {
        // buraya konuşma filan etkileşimlerin yaz
    }

    @Override
    public String getType() {
       return type;
    }

    @Override
    public void showInfo() {
        System.out.println("Name: " + name + "\nType: " + type +"\nHP: " + HP + "\nAttack: "+attack + "\nStamina: " + stamina + "\nMoney: " + money + "\nLevel: " + level + "\nXP: " + XP + "\nPosition: " + position.toString());
    }

    @Override
    public void move(int x, int y) {
        playerPosition.setVector2(new Vector2(playerPosition.getX() + x, playerPosition.getY() + y));
    }

    @Override
    public char getChar() {
        return 'P';
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = stamina;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getXP() {
        return XP;
    }

    public void setXP(int XP) {
        this.XP = XP;
    }
}
