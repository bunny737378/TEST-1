package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rd1 extends ch8 {
    @Override // defpackage.ch8
    public final void b(Object obj, Object obj2, Object obj3) throws Exception {
        jjd jjdVar = (jjd) obj2;
        ((String) obj).getClass();
        if (jjdVar instanceof qd1) {
            ds.r("Check failed.");
        } else {
            jjdVar.close();
        }
    }
}
