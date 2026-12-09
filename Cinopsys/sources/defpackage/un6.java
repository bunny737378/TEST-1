package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class un6 {
    public static final al0 a;

    static {
        eki ekiVar;
        kg2 kg2VarA = r1d.a(Map.class);
        try {
            eki ekiVarD = r1d.d(tn6.class, kd7.c);
            ld7 ld7Var = ld7.q;
            kd7 kd7Var = new kd7(ld7Var, ekiVarD);
            kd7 kd7Var2 = new kd7(ld7Var, r1d.c(Object.class));
            s1d s1dVar = r1d.a;
            kg2 kg2VarA2 = r1d.a(Map.class);
            List listAsList = Arrays.asList(kd7Var, kd7Var2);
            s1dVar.getClass();
            listAsList.getClass();
            ekiVar = new eki(kg2VarA2, listAsList, 2);
        } catch (Throwable unused) {
            ekiVar = null;
        }
        a = new al0("EngineCapabilities", new aki(kg2VarA, false, ekiVar));
        ual.a0(tq6.a);
    }
}
