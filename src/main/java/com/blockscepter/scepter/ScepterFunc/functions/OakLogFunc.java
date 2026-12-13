package com.blockscepter.scepter.ScepterFunc.functions;

//对应数据包 scepter_use/oak_log：生成橡树并把范围内实体抬升 8 格
public class OakLogFunc extends TreePlaceFunc {
    @Override
    protected String featureId(){return "oak";}

    @Override
    protected double liftHeight(){return 8;}
}
