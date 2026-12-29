package com.example.cardgame_yo_gi_oh_project;

public class Item_card {
    private int ID;
    private int pic;

    public Item_card(int pic, int ID) {
        this.pic = pic;
        this.ID = ID;
    }

    public int getPic() {
        return pic;
    }

    public void setPic(int pic) {
        this.pic = pic;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }
}
