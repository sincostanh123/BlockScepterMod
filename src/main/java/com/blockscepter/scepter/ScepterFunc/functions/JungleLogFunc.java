package com.blockscepter.scepter.ScepterFunc.functions;

//对应数据包 scepter_use/jungle_log：生成巨型丛林树并把范围内实体抬升 35 格
public class JungleLogFunc extends TreePlaceFunc {
    @Override
    protected String featureId(){return "mega_jungle_tree";}

    @Override
    protected double liftHeight(){return 35;}
}
