package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lq6 {
    public static final hi2 b = new hi2((byte) 14);
    public static final al0 c;
    public final ArrayList a = new ArrayList();

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(lq6.class);
        try {
            ekiVarC = r1d.c(lq6.class);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        c = new al0("HttpSend", new aki(kg2VarA, false, ekiVarC));
    }
}
