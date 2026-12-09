package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ArrayList y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd(ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = arrayList;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((bd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 1:
                ((bd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                break;
            case 2:
                ((bd) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            default:
                ((bd) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.y;
        switch (b) {
            case 0:
                bd bdVar = new bd(arrayList, ja3Var, (byte) 0);
                bdVar.x = obj;
                return bdVar;
            case 1:
                bd bdVar2 = new bd(arrayList, ja3Var, (byte) 1);
                bdVar2.x = obj;
                return bdVar2;
            case 2:
                bd bdVar3 = new bd(arrayList, ja3Var, (byte) 2);
                bdVar3.x = obj;
                return bdVar3;
            default:
                bd bdVar4 = new bd(arrayList, ja3Var, (byte) 3);
                bdVar4.x = obj;
                return bdVar4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(id.d, ql2.R0(this.y, ",", null, null, new k5((byte) 26), 30));
                break;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(nuc.f, ql2.R0(this.y, ",", null, null, new ysc((byte) 2), 30));
                break;
            case 2:
                List list = (List) this.x;
                d26.N(obj);
                arrayList.addAll(list);
                break;
            default:
                List list2 = (List) this.x;
                d26.N(obj);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    rti rtiVarL = qsh.L((uti) it.next());
                    if (rtiVarL != null) {
                        arrayList.add(rtiVarL);
                    }
                }
                break;
        }
        return woiVar;
    }
}
