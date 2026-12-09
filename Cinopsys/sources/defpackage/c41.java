package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class c41 {
    public static final hb7 a = dtk.b(new n3((byte) 18));

    public static qyc a(l1g l1gVar) {
        qyc qycVarM = bn1.m(l1gVar);
        try {
            qyc qycVarG = qycVarM.g();
            return (qycVarG.request(2L) && qycVarG.r() == 8075) ? new qyc(new k66(qycVarM)) : qycVarM;
        } catch (Throwable th) {
            qycVarM.close();
            throw th;
        }
    }
}
