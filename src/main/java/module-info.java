module org.openmarkov.learning.metric {
    requires org.openmarkov.core;
    requires org.openmarkov.learning.core;
    requires org.openmarkov.learning.algorithm;
    
    exports org.openmarkov.learning.metric.aic;
    exports org.openmarkov.learning.metric.bayesian;
    exports org.openmarkov.learning.metric.bde;
    exports org.openmarkov.learning.metric.entropy;
    exports org.openmarkov.learning.metric.k2;
    exports org.openmarkov.learning.metric.mdlm;
}
