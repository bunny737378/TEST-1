package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class rp6 {
    public static final al0 a;

    static {
        eki ekiVarD;
        eki ekiVarC;
        eki ekiVarE;
        eki ekiVarE2;
        eki ekiVarE3;
        ld7 ld7Var = ld7.q;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        nf7.a("io.ktor.client.plugins.HttpRequestRetry");
        int i = qp6.z;
        kg2 kg2VarA = r1d.a(bi2.class);
        eki ekiVarE4 = null;
        try {
            kd7 kd7Var = kd7.c;
            kg2 kg2VarA2 = r1d.a(ai2.class);
            r1d.a.getClass();
            dki dkiVar = new dki(kg2VarA2);
            r1d.b(dkiVar, r1d.c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            ekiVarD = r1d.d(bi2.class, new kd7(ld7Var, new eki(dkiVar, list, 0)));
        } catch (Throwable unused) {
            ekiVarD = null;
        }
        new al0("RetryFeature", new aki(kg2VarA, false, ekiVarD));
        kg2 kg2VarA3 = r1d.a(Integer.class);
        try {
            ekiVarC = r1d.c(cls2);
        } catch (Throwable unused2) {
            ekiVarC = null;
        }
        a = new al0("MaxRetriesPerRequestAttributeKey", new aki(kg2VarA3, false, ekiVarC));
        kg2 kg2VarA4 = r1d.a(vt5.class);
        boolean zK = bki.K(3, null);
        try {
            kd7 kd7Var2 = kd7.c;
            ekiVarE = r1d.e(vt5.class, new kd7(ld7Var, r1d.c(gq6.class)), new kd7(ld7Var, r1d.c(fp6.class)), new kd7(ld7Var, r1d.c(up6.class)), new kd7(ld7Var, r1d.c(cls)));
        } catch (Throwable unused3) {
            ekiVarE = null;
        }
        new al0("ShouldRetryPerRequestAttributeKey", new aki(kg2VarA4, zK, ekiVarE));
        kg2 kg2VarA5 = r1d.a(vt5.class);
        boolean zK2 = bki.K(3, null);
        try {
            kd7 kd7Var3 = kd7.c;
            ekiVarE2 = r1d.e(vt5.class, new kd7(ld7Var, r1d.c(gq6.class)), new kd7(ld7Var, r1d.c(ip6.class)), new kd7(ld7Var, r1d.c(Throwable.class)), new kd7(ld7Var, r1d.c(cls)));
        } catch (Throwable unused4) {
            ekiVarE2 = null;
        }
        new al0("ShouldRetryOnExceptionPerRequestAttributeKey", new aki(kg2VarA5, zK2, ekiVarE2));
        kg2 kg2VarA6 = r1d.a(ut5.class);
        boolean zK3 = bki.K(2, null);
        try {
            kd7 kd7Var4 = kd7.c;
            ekiVarE3 = r1d.e(ut5.class, new kd7(ld7Var, r1d.c(fq6.class)), new kd7(ld7Var, r1d.c(ip6.class)), new kd7(ld7Var, r1d.c(woi.class)));
        } catch (Throwable unused5) {
            ekiVarE3 = null;
        }
        new al0("ModifyRequestPerRequestAttributeKey", new aki(kg2VarA6, zK3, ekiVarE3));
        kg2 kg2VarA7 = r1d.a(ut5.class);
        boolean zK4 = bki.K(2, null);
        try {
            kd7 kd7Var5 = kd7.c;
            ekiVarE4 = r1d.e(ut5.class, new kd7(ld7Var, r1d.c(eq6.class)), new kd7(ld7Var, r1d.c(cls2)), new kd7(ld7Var, r1d.c(Long.TYPE)));
        } catch (Throwable unused6) {
        }
        new al0("RetryDelayPerRequestAttributeKey", new aki(kg2VarA7, zK4, ekiVarE4));
    }
}
