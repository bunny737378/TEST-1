package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ni8 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ni8(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 4;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ni8 ni8Var = new ni8(i, (ja3) obj4, (byte) 0);
                ni8Var.y = (a7a) obj;
                ni8Var.z = (m7h) obj2;
                ni8Var.x = zBooleanValue;
                return ni8Var.x(woiVar);
            default:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                ni8 ni8Var2 = new ni8(i, (ja3) obj4, (byte) 1);
                ni8Var2.y = (Set) obj;
                ni8Var2.z = (wv0) obj2;
                ni8Var2.x = zBooleanValue2;
                return ni8Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                a7a a7aVar = (a7a) this.y;
                m7h m7hVar = (m7h) this.z;
                boolean z = this.x;
                d26.N(obj);
                return Boolean.valueOf(z || (a7aVar.b && m7hVar.g));
            default:
                Set set = (Set) this.y;
                wv0 wv0Var = (wv0) this.z;
                boolean z2 = this.x;
                d26.N(obj);
                if (z2 || !set.contains(wv0Var)) {
                    return null;
                }
                return wv0Var;
        }
    }
}
