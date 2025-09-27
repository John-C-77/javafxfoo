package kr.co.systemh.jbank.models;

import kr.co.systemh.jbank.views.ViewFactory;

public class Model {

    private  static Model model;
    private  final ViewFactory viewFactory;

    public Model() {
        this.viewFactory = new ViewFactory();
    }

    public static synchronized Model getInstance() {

        if (Model.model == null) {
            Model.model = new Model();
        }

        return  Model.model;
    }


    public ViewFactory getViewFactory() {
        return viewFactory;
    }
}
