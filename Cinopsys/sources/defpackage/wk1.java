package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class wk1 {
    public static final al0 a;
    public static final al0 b;
    public static final ai2 c;

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(t4c.class);
        eki ekiVarC2 = null;
        try {
            ekiVarC = r1d.c(t4c.class);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        a = new al0("UploadProgressListenerAttributeKey", new aki(kg2VarA, false, ekiVarC));
        kg2 kg2VarA2 = r1d.a(t4c.class);
        try {
            ekiVarC2 = r1d.c(t4c.class);
        } catch (Throwable unused2) {
        }
        b = new al0("DownloadProgressListenerAttributeKey", new aki(kg2VarA2, false, ekiVarC2));
        c = d26.p("BodyProgress", new n3((byte) 20));
    }
}
