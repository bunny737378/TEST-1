package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ow0 extends ojg implements yt5 {
    public /* synthetic */ String A;
    public final /* synthetic */ wv0 B;
    public /* synthetic */ boolean w;
    public /* synthetic */ boolean x;
    public /* synthetic */ Set y;
    public /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow0(wv0 wv0Var, ja3 ja3Var) {
        super(6, ja3Var);
        this.B = wv0Var;
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        ow0 ow0Var = new ow0(this.B, (ja3) obj6);
        ow0Var.w = zBooleanValue;
        ow0Var.x = zBooleanValue2;
        ow0Var.y = (Set) obj3;
        ow0Var.z = (String) obj4;
        ow0Var.A = (String) obj5;
        return ow0Var.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        boolean z = this.w;
        boolean z2 = this.x;
        Set set = this.y;
        String str2 = this.z;
        String str3 = this.A;
        d26.N(obj);
        if (str2 == null) {
            str = str3;
        } else {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                str = str2;
            } else {
                str = str3;
            }
        }
        wv0 wv0Var = this.B;
        return new hw0(wv0Var, z, z2, set.contains(wv0Var), str);
    }
}
