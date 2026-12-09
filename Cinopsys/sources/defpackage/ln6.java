package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class ln6 implements hc3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater v;
    public static final al0 w;
    public final jn6 q;
    private volatile /* synthetic */ int received = 0;
    public fp6 t;
    public up6 u;

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(Object.class);
        try {
            ekiVarC = r1d.c(Object.class);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        w = new al0("CustomResponse", new aki(kg2VarA, false, ekiVarC));
        v = AtomicIntegerFieldUpdater.newUpdater(ln6.class, "received");
    }

    public ln6(jn6 jn6Var) {
        this.q = jn6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
    
        if (r8 == r5) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.aki r7, defpackage.la3 r8) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln6.a(aki, la3):java.lang.Object");
    }

    public boolean b() {
        return false;
    }

    public final fp6 c() {
        fp6 fp6Var = this.t;
        if (fp6Var != null) {
            return fp6Var;
        }
        e77.X("request");
        throw null;
    }

    public final up6 d() {
        up6 up6Var = this.u;
        if (up6Var != null) {
            return up6Var;
        }
        e77.X("response");
        throw null;
    }

    public final j23 getAttributes() {
        return c().getAttributes();
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return d().i();
    }

    public final String toString() {
        return "HttpClientCall[" + c().y() + ", " + d().e() + ']';
    }
}
