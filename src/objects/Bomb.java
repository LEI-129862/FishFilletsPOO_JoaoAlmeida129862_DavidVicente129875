    package objects;

    import pt.iscte.poo.game.Room;
    public class Bomb extends MovableObject{
        public Bomb(Room room) {
            super(room);
        }

        private boolean isFalling = false;

        public String getName() {
            return "bomb";
        }

        public int getLayer() {
            return 1;
        }

        public boolean isHeavy() {
            return false;
        }
        public boolean hasGravity() {
            return true;
        }

        public boolean isFalling() {
            return isFalling;
        }

        public void setFalling(boolean falling) {
            isFalling = falling;
        }
        
    }
