package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pkj extends ojg implements vt5 {
    public /* synthetic */ String A;
    public final /* synthetic */ m1d B;
    public final /* synthetic */ a5k C;
    public final /* synthetic */ rkj D;
    public final /* synthetic */ m1d E;
    public final /* synthetic */ HashSet F;
    public m1d w;
    public int x;
    public byte y;
    public /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pkj(m1d m1dVar, a5k a5kVar, rkj rkjVar, m1d m1dVar2, HashSet hashSet, ja3 ja3Var) {
        super(3, ja3Var);
        this.B = m1dVar;
        this.C = a5kVar;
        this.D = rkjVar;
        this.E = m1dVar2;
        this.F = hashSet;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        m1d m1dVar = this.E;
        HashSet hashSet = this.F;
        pkj pkjVar = new pkj(this.B, this.C, this.D, m1dVar, hashSet, (ja3) obj3);
        pkjVar.z = (List) obj;
        pkjVar.A = (String) obj2;
        return pkjVar.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0095 A[SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        m1d m1dVar;
        int iIntValue;
        HashSet hashSet;
        Object objT;
        ArrayList arrayList;
        Iterator it;
        String str;
        List list = this.z;
        String str2 = this.A;
        byte b = this.y;
        woi woiVar = woi.a;
        a5k a5kVar = this.C;
        rkj rkjVar = this.D;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                i = this.x;
                m1dVar = this.w;
                d26.N(obj);
                iIntValue = ((Number) obj).intValue();
                m1dVar.q = i + iIntValue;
                m1d m1dVar2 = this.E;
                m1dVar2.q = list.size() + m1dVar2.q;
                hashSet = this.F;
                if (hashSet != null) {
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        str = ((gfj) it.next()).i;
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                    hashSet.addAll(arrayList);
                }
                if (str2 != null) {
                    l6k l6kVar = rkjVar.c;
                    this.z = null;
                    this.A = null;
                    this.w = null;
                    this.y = (byte) 3;
                    l6kVar.getClass();
                    objT = l6kVar.t(a5kVar.q, str2, this);
                    if (objT != jc3Var) {
                        objT = woiVar;
                    }
                    if (objT == jc3Var) {
                    }
                }
                return woiVar;
            }
            if (b != 2) {
                if (b == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.x;
            m1dVar = this.w;
            d26.N(obj);
            iIntValue = ((Number) obj).intValue();
            m1dVar.q = i + iIntValue;
            m1d m1dVar3 = this.E;
            m1dVar3.q = list.size() + m1dVar3.q;
            hashSet = this.F;
            if (hashSet != null) {
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    str = ((gfj) it.next()).i;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                hashSet.addAll(arrayList);
            }
            if (str2 != null) {
                l6k l6kVar2 = rkjVar.c;
                this.z = null;
                this.A = null;
                this.w = null;
                this.y = (byte) 3;
                l6kVar2.getClass();
                objT = l6kVar2.t(a5kVar.q, str2, this);
                if (objT != jc3Var) {
                    objT = woiVar;
                }
                if (objT == jc3Var) {
                }
            }
            return woiVar;
        }
        d26.N(obj);
        m1d m1dVar4 = this.B;
        i = m1dVar4.q;
        int iOrdinal = a5kVar.ordinal();
        if (iOrdinal == 0) {
            this.z = list;
            this.A = str2;
            this.w = m1dVar4;
            this.x = i;
            this.y = (byte) 1;
            Object objB = rkjVar.b(list, this);
            if (objB != jc3Var) {
                m1dVar = m1dVar4;
                obj = objB;
                iIntValue = ((Number) obj).intValue();
                m1dVar.q = i + iIntValue;
                m1d m1dVar5 = this.E;
                m1dVar5.q = list.size() + m1dVar5.q;
                hashSet = this.F;
                if (hashSet != null) {
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        str = ((gfj) it.next()).i;
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                    hashSet.addAll(arrayList);
                }
                if (str2 != null) {
                    l6k l6kVar3 = rkjVar.c;
                    this.z = null;
                    this.A = null;
                    this.w = null;
                    this.y = (byte) 3;
                    l6kVar3.getClass();
                    objT = l6kVar3.t(a5kVar.q, str2, this);
                    if (objT != jc3Var) {
                        objT = woiVar;
                    }
                    if (objT == jc3Var) {
                    }
                }
                return woiVar;
            }
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            this.z = list;
            this.A = str2;
            this.w = m1dVar4;
            this.x = i;
            this.y = (byte) 2;
            Object objC = rkjVar.c(list, this);
            if (objC != jc3Var) {
                m1dVar = m1dVar4;
                obj = objC;
                iIntValue = ((Number) obj).intValue();
                m1dVar.q = i + iIntValue;
                m1d m1dVar6 = this.E;
                m1dVar6.q = list.size() + m1dVar6.q;
                hashSet = this.F;
                if (hashSet != null) {
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        str = ((gfj) it.next()).i;
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                    hashSet.addAll(arrayList);
                }
                if (str2 != null) {
                    l6k l6kVar4 = rkjVar.c;
                    this.z = null;
                    this.A = null;
                    this.w = null;
                    this.y = (byte) 3;
                    l6kVar4.getClass();
                    objT = l6kVar4.t(a5kVar.q, str2, this);
                    if (objT != jc3Var) {
                        objT = woiVar;
                    }
                    if (objT == jc3Var) {
                    }
                }
                return woiVar;
            }
        }
        return jc3Var;
    }
}
