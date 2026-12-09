package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class vn6 {
    public static final dc3 a = new dc3("call-context");
    public static final al0 b;

    static {
        eki ekiVarD;
        kg2 kg2VarA = r1d.a(nn6.class);
        try {
            ekiVarD = r1d.d(nn6.class, kd7.c);
        } catch (Throwable unused) {
            ekiVarD = null;
        }
        b = new al0("client-config", new aki(kg2VarA, false, ekiVarD));
    }
}
