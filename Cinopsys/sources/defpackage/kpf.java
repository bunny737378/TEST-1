package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class kpf extends ojg implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ lpf C;
    public String w;
    public List x;
    public ih0 y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kpf(lpf lpfVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = lpfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((kpf) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        kpf kpfVar = new kpf(this.C, ja3Var);
        kpfVar.B = obj;
        return kpfVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b4 A[LOOP:0: B:18:0x00ae->B:20:0x00b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e8 A[LOOP:1: B:22:0x00e2->B:24:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x011c  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String strH;
        long jA;
        Object objM0;
        Object objM1;
        String str;
        List list;
        q8e q8eVar;
        ih0 ih0Var;
        ArrayList arrayList;
        Iterator it;
        ih0 ih0Var2;
        ArrayList arrayList2;
        Iterator it2;
        ArrayList arrayListF1;
        ih0 ih0Var3;
        hc3 hc3Var = (hc3) this.B;
        byte b = this.A;
        byte b2 = 10;
        lpf lpfVar = this.C;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            strH = lpfVar.a.h();
            gu3 gu3Var = gu3.a;
            jA = gu3.A() - lpf.h;
            ate ateVar = lpfVar.c;
            this.B = hc3Var;
            this.w = strH;
            this.z = jA;
            this.A = (byte) 1;
            objM0 = leg.M0(this, new w41(jA, ja3Var, (byte) 16), ateVar.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            jA = this.z;
            strH = this.w;
            d26.N(obj);
            objM0 = obj;
        } else {
            if (b == 2) {
                long j = this.z;
                list = this.x;
                String str2 = this.w;
                d26.N(obj);
                jA = j;
                str = str2;
                objM1 = obj;
                List list2 = (List) objM1;
                ef8 ef8Var = lpfVar.g;
                list.size();
                list2.size();
                int i = r8e.a;
                q8eVar = new q8e(4);
                ih0Var = new ih0((byte) 3);
                arrayList = new ArrayList(rl2.t0(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    ih0 ih0Var4 = ih0Var;
                    arrayList.add(i53.c(hc3Var, null, new w75(q8eVar, this.C, ih0Var4, it.next(), str, (ja3) null, (byte) 3), 3));
                    ih0Var = ih0Var4;
                }
                ih0Var2 = ih0Var;
                arrayList2 = new ArrayList(rl2.t0(list2, 10));
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(i53.c(hc3Var, null, new w75(q8eVar, this.C, ih0Var2, it2.next(), str, (ja3) null, (byte) 4), 3));
                }
                arrayListF1 = ql2.f1(arrayList, arrayList2);
                this.B = null;
                this.w = null;
                this.x = null;
                this.y = ih0Var2;
                this.z = jA;
                this.A = (byte) 3;
                if (jn4.t(arrayListF1, this) != jc3Var) {
                    ih0Var3 = ih0Var2;
                }
                return jc3Var;
            }
            if (b != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ih0Var3 = this.y;
            d26.N(obj);
        }
        ef8 ef8Var2 = lpfVar.g;
        AtomicInteger atomicInteger = (AtomicInteger) ih0Var3.b;
        AtomicInteger atomicInteger2 = (AtomicInteger) ih0Var3.f;
        AtomicInteger atomicInteger3 = (AtomicInteger) ih0Var3.e;
        AtomicInteger atomicInteger4 = (AtomicInteger) ih0Var3.c;
        Objects.toString(atomicInteger);
        Objects.toString(atomicInteger4);
        Objects.toString(atomicInteger3);
        Objects.toString(atomicInteger2);
        return new yof(((AtomicInteger) ih0Var3.a).get(), ((AtomicInteger) ih0Var3.b).get(), atomicInteger4.get(), ((AtomicInteger) ih0Var3.d).get(), atomicInteger3.get(), atomicInteger2.get());
        List list3 = (List) objM0;
        mv9 mv9Var = lpfVar.d;
        this.B = hc3Var;
        this.w = strH;
        this.x = list3;
        this.z = jA;
        this.A = (byte) 2;
        objM1 = leg.M0(this, new w41(jA, ja3Var, b2), mv9Var.a, true, false);
        if (objM1 != jc3Var) {
            str = strH;
            list = list3;
            List list4 = (List) objM1;
            ef8 ef8Var3 = lpfVar.g;
            list.size();
            list4.size();
            int i2 = r8e.a;
            q8eVar = new q8e(4);
            ih0Var = new ih0((byte) 3);
            arrayList = new ArrayList(rl2.t0(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                ih0 ih0Var5 = ih0Var;
                arrayList.add(i53.c(hc3Var, null, new w75(q8eVar, this.C, ih0Var5, it.next(), str, (ja3) null, (byte) 3), 3));
                ih0Var = ih0Var5;
            }
            ih0Var2 = ih0Var;
            arrayList2 = new ArrayList(rl2.t0(list4, 10));
            it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(i53.c(hc3Var, null, new w75(q8eVar, this.C, ih0Var2, it2.next(), str, (ja3) null, (byte) 4), 3));
            }
            arrayListF1 = ql2.f1(arrayList, arrayList2);
            this.B = null;
            this.w = null;
            this.x = null;
            this.y = ih0Var2;
            this.z = jA;
            this.A = (byte) 3;
            if (jn4.t(arrayListF1, this) != jc3Var) {
                ih0Var3 = ih0Var2;
                ef8 ef8Var4 = lpfVar.g;
                AtomicInteger atomicInteger5 = (AtomicInteger) ih0Var3.b;
                AtomicInteger atomicInteger6 = (AtomicInteger) ih0Var3.f;
                AtomicInteger atomicInteger7 = (AtomicInteger) ih0Var3.e;
                AtomicInteger atomicInteger8 = (AtomicInteger) ih0Var3.c;
                Objects.toString(atomicInteger5);
                Objects.toString(atomicInteger8);
                Objects.toString(atomicInteger7);
                Objects.toString(atomicInteger6);
                return new yof(((AtomicInteger) ih0Var3.a).get(), ((AtomicInteger) ih0Var3.b).get(), atomicInteger8.get(), ((AtomicInteger) ih0Var3.d).get(), atomicInteger7.get(), atomicInteger6.get());
            }
        }
        return jc3Var;
    }
}
