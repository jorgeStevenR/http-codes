package com.devsenior.jorge.httpcode.model;

public class House {
    private String color;
    private Integer numWindows;
    private String adrres;
    private Boolean haveGarage;

    public static HouseBuilder builder(){
        return new HouseBuilder();
    }

    public House() {
    }

    public House(String color, Integer numWindows, String adrres, Boolean haveGarage) {
        this.color = color;
        this.numWindows = numWindows;
        this.adrres = adrres;
        this.haveGarage = haveGarage;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getNumWindows() {
        return numWindows;
    }

    public void setNumWindows(Integer numWindows) {
        this.numWindows = numWindows;
    }

    public String getAdrres() {
        return adrres;
    }

    public void setAdrres(String adrres) {
        this.adrres = adrres;
    }

    public Boolean getHaveGarage() {
        return haveGarage;
    }

    public void setHaveGarage(Boolean haveGarage) {
        this.haveGarage = haveGarage;
    }

    public static class HouseBuilder {
        private String color;
        private Integer numWindows;
        private String adrres;
        private Boolean haveGarage = Boolean.FALSE;

        public HouseBuilder color(String color) {
            this.color = color;
            return this;
        }

        public HouseBuilder numWindows(Integer numWindows) {
            this.numWindows = numWindows;
            return this;
        }

        public HouseBuilder adrres(String adrres) {
            this.adrres = adrres;
            return this;
        }

        public HouseBuilder haveGarage(Boolean haveGarage) {
            this.haveGarage = haveGarage;
            return this;
        }

        public House build(){
            return new House(color,numWindows,adrres,haveGarage);
        }
    }
}
