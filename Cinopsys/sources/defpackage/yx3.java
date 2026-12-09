package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class yx3 {
    public static final al0 a;
    public static final ff8 b;

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(woi.class);
        try {
            ekiVarC = r1d.c(woi.class);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        a = new al0("ValidateMark", new aki(kg2VarA, false, ekiVarC));
        b = nf7.a("io.ktor.client.plugins.DefaultResponseValidation");
    }
}
