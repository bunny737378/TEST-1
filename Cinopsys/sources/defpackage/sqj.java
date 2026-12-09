package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sqj extends ojg implements vt5 {
    public final /* synthetic */ m1d A;
    public final /* synthetic */ xqj B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ m1d E;
    public final /* synthetic */ HashSet F;
    public m1d w;
    public int x;
    public boolean y;
    public /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqj(m1d m1dVar, xqj xqjVar, String str, String str2, m1d m1dVar2, HashSet hashSet, ja3 ja3Var) {
        super(3, ja3Var);
        this.A = m1dVar;
        this.B = xqjVar;
        this.C = str;
        this.D = str2;
        this.E = m1dVar2;
        this.F = hashSet;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        m1d m1dVar = this.E;
        HashSet hashSet = this.F;
        sqj sqjVar = new sqj(this.A, this.B, this.C, this.D, m1dVar, hashSet, (ja3) obj3);
        sqjVar.z = (List) obj;
        return sqjVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws xvj {
        int i;
        m1d m1dVar;
        List list = this.z;
        boolean z = this.y;
        if (!z) {
            d26.N(obj);
            m1d m1dVar2 = this.A;
            i = m1dVar2.q;
            this.z = list;
            this.w = m1dVar2;
            this.x = i;
            this.y = true;
            List list2 = xqj.j;
            Object objE = this.B.e(this, this.C, this.D, list);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
            m1dVar = m1dVar2;
            obj = objE;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.x;
            m1dVar = this.w;
            d26.N(obj);
        }
        m1dVar.q = ((Number) obj).intValue() + i;
        m1d m1dVar3 = this.E;
        m1dVar3.q = list.size() + m1dVar3.q;
        HashSet hashSet = this.F;
        if (hashSet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Long l = ((gfj) it.next()).b;
                String strValueOf = l != null ? String.valueOf(l.longValue()) : null;
                if (strValueOf != null) {
                    arrayList.add(strValueOf);
                }
            }
            hashSet.addAll(arrayList);
        }
        return woi.a;
    }
}
