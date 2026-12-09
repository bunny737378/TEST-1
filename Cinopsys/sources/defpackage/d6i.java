package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d6i extends ojg implements ut5 {
    public final /* synthetic */ m1d A;
    public final /* synthetic */ LinkedHashSet B;
    public final /* synthetic */ Set C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f7i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6i(f7i f7iVar, m1d m1dVar, LinkedHashSet linkedHashSet, Set set, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = f7iVar;
        this.A = m1dVar;
        this.B = linkedHashSet;
        this.C = set;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((d6i) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                d6i d6iVar = new d6i(this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                d6iVar.y = obj;
                return d6iVar;
            default:
                d6i d6iVar2 = new d6i(this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                d6iVar2.y = obj;
                return d6iVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        m1d m1dVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                List list = (List) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    f7i f7iVar = this.z;
                    ahd ahdVar = f7iVar.a;
                    yz8 yz8Var = new yz8(list, this.B, this.C, f7iVar, (ja3) null, (byte) 3);
                    this.y = list;
                    this.x = true;
                    if (ahdVar.a(this, yz8Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                m1dVar.q = list.size() + m1dVar.q;
                return woiVar;
            default:
                List list2 = (List) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    f7i f7iVar2 = this.z;
                    ahd ahdVar2 = f7iVar2.a;
                    yz8 yz8Var2 = new yz8(list2, this.B, this.C, f7iVar2, (ja3) null, (byte) 5);
                    this.y = list2;
                    this.x = true;
                    if (ahdVar2.a(this, yz8Var2) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                m1dVar.q = list2.size() + m1dVar.q;
                return woiVar;
        }
    }
}
