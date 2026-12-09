package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class mo9 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ LinkedHashSet B;
    public final /* synthetic */ ym9 C;
    public final /* synthetic */ cmh D;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ap9 y;
    public final /* synthetic */ Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo9(ap9 ap9Var, Map map, boolean z, LinkedHashSet linkedHashSet, ym9 ym9Var, cmh cmhVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = ap9Var;
        this.z = map;
        this.A = z;
        this.B = linkedHashSet;
        this.C = ym9Var;
        this.D = cmhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((mo9) v((ja3) obj2, (rm9) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        mo9 mo9Var = new mo9(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
        mo9Var.x = obj;
        return mo9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rm9 rm9Var = (rm9) this.x;
        boolean z = this.w;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        List list = (List) this.z.get(rm9Var);
        cmh cmhVar = this.D;
        boolean z2 = this.A;
        LinkedHashSet linkedHashSet = this.B;
        ap9 ap9Var = this.y;
        lo9 lo9Var = new lo9(z2, linkedHashSet, ap9Var, this.C, rm9Var, cmhVar, null);
        this.x = null;
        this.w = true;
        Set set = ap9.x;
        Enum enumA = ap9Var.a(list, lo9Var, this);
        jc3 jc3Var = jc3.q;
        return enumA == jc3Var ? jc3Var : enumA;
    }
}
