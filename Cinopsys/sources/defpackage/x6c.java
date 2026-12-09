package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x6c extends ojg implements wt5 {
    public /* synthetic */ boolean w;
    public /* synthetic */ boolean x;

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        x6c x6cVar = new x6c(4, (ja3) obj4);
        x6cVar.w = zBooleanValue;
        x6cVar.x = zBooleanValue2;
        return x6cVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        boolean z2 = this.x;
        d26.N(obj);
        return new k3b(Boolean.valueOf(z), Boolean.valueOf(z2));
    }
}
