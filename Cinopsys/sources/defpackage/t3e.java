package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t3e extends ojg implements vt5 {
    public /* synthetic */ int w;
    public /* synthetic */ boolean x;

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        t3e t3eVar = new t3e(3, (ja3) obj3);
        t3eVar.w = iIntValue;
        t3eVar.x = zBooleanValue;
        return t3eVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i = this.w;
        boolean z = this.x;
        d26.N(obj);
        if (z) {
            i = Integer.MAX_VALUE;
        }
        return new Integer(i);
    }
}
