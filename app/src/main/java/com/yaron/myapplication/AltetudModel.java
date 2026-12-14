package com.yaron.myapplication;

public class AltetudModel {
    public double getPA(double staticPressure)
    {
        return (1 - java.lang.Math.pow((staticPressure / 1013.25), 0.190284) * 145366.45);
    }
}
