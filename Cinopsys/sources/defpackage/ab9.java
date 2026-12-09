package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ab9 extends w67 {
    default xa9 B(int i, int i2, xs xsVar, m0 m0Var, p0 p0Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            j17.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new za9(i, i2, xsVar, m0Var, this, p0Var);
    }

    default xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            j17.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ya9(i, i2, map, p60Var, this, gt5Var);
    }

    default xa9 a0(int i, int i2, Map map, gt5 gt5Var) {
        return X(i, i2, map, null, gt5Var);
    }
}
