package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aq9 extends o9e {
    public final List q;
    public final String t;

    /* JADX WARN: Illegal instructions before constructor call */
    public aq9(String str, ArrayList arrayList) {
        String strR;
        str.getClass();
        if (arrayList.size() == 1) {
            strR = cg5.r(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", str, "', but it was missing");
        } else {
            strR = "Fields " + arrayList + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(strR, null, arrayList, str);
    }

    public aq9(String str, aq9 aq9Var, List list, String str2) {
        super(str, aq9Var);
        this.q = list;
        this.t = str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aq9(String str, String str2) {
        this(bjb.q("Field '", str, "' is required for type with serial name '", str2, "', but it was missing"), null, bn1.N(str), str2);
        str2.getClass();
    }
}
