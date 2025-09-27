public class Enemy extends Entity implements Attackable, Damageable, Temproray{
    private final String type;
    private int HP;
    private int attack;
    //Enemy isdead true ise haritada olmaz yoksa olur
    private boolean isDead = false;
    public Enemy(String name , String type, int HP, int attack, Vector2 position) {
        super(name,position);
        this.type = type;
        this.HP = HP;
        this.attack = attack;
    }

    @Override
    public int getHP() {
        return 0;
    }

    @Override
    public int getAttack() {
        return 0;
    }

    @Override
    public void interact() {

    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void showInfo() {
        System.out.println("Name: " + name + "\nType: " + type +"\nHP: " + HP + "\nAttack: "+ attack +"\nPosition: " + position.toString());
    }

    @Override
    public boolean getTemprorary() {
        return isDead;
    }

    @Override
    public char getChar() {
        return 'E';
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDead(boolean dead) {
        isDead = dead;
    }
}
