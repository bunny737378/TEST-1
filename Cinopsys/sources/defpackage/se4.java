package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class se4 {
    public static final al0 a;
    public static final al0 b;
    public static final cvg c;
    public static final ai2 d;

    static {
        eki ekiVarC;
        eki ekiVarC2;
        kg2 kg2VarA = r1d.a(woi.class);
        eki ekiVarD = null;
        try {
            ekiVarC = r1d.c(woi.class);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        a = new al0("SkipSaveBody", new aki(kg2VarA, false, ekiVarC));
        kg2 kg2VarA2 = r1d.a(woi.class);
        try {
            ekiVarC2 = r1d.c(woi.class);
        } catch (Throwable unused2) {
            ekiVarC2 = null;
        }
        b = new al0("ResponseBodySaved", new aki(kg2VarA2, false, ekiVarC2));
        c = new cvg(new np2((byte) 17));
        d = d26.p("SaveBody", new xd2((byte) 22));
        int i = re4.z;
        kg2 kg2VarA3 = r1d.a(bi2.class);
        try {
            kd7 kd7Var = kd7.c;
            kg2 kg2VarA4 = r1d.a(ai2.class);
            ld7 ld7Var = ld7.q;
            r1d.a.getClass();
            dki dkiVar = new dki(kg2VarA4);
            r1d.b(dkiVar, r1d.c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            ekiVarD = r1d.d(bi2.class, new kd7(ld7Var, new eki(dkiVar, list, 0)));
        } catch (Throwable unused3) {
        }
        new al0("DoubleReceivePlugin", new aki(kg2VarA3, false, ekiVarD));
    }
}
