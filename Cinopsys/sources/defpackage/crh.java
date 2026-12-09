package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class crh {
    public static final or0 a;

    static {
        List list = Collections.EMPTY_LIST;
        if (list.size() <= 32) {
            a = new or0(Collections.unmodifiableList(list));
        } else {
            ds.r("Invalid size");
        }
    }

    public crh(or0 or0Var) {
        xuh.q("parent", or0Var);
    }
}
