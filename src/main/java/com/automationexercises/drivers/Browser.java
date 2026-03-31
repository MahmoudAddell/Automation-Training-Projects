package com.automationexercises.drivers;

public enum Browser {
    CHROME {
        @Override
        public AbstractDriver getdirverfactory() {
            return new ChromeFactory();
        }
    },
    EDGE {
        @Override
        public AbstractDriver getdirverfactory() {
            return new  EdgeFactory();
        }
    };
    public abstract AbstractDriver getdirverfactory  ();
}
