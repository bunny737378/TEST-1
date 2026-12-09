package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a8 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ boolean y;
    public t8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(boolean z, dd3 dd3Var, t8 t8Var, int i, String str, z8 z8Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = z;
        this.B = dd3Var;
        this.z = t8Var;
        this.A = i;
        this.C = str;
        this.D = z8Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((a8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new a8((ec5) this.D, (t8) this.C, this.y, this.A, ja3Var);
            default:
                return new a8(this.y, (dd3) this.B, this.z, this.A, (String) this.C, (z8) this.D, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[LOOP:3: B:43:0x00ca->B:105:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[LOOP:4: B:44:0x00cb->B:106:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[LOOP:0: B:22:0x0052->B:93:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        t8 t8Var;
        Integer num;
        t8 t8Var2;
        int i;
        Collection collection;
        Iterator it;
        w8 w8Var;
        Iterator it2;
        int i2;
        ArrayList arrayList;
        Iterator it3;
        Integer num2;
        int i3;
        byte b = this.w;
        Object obj2 = this.C;
        int i4 = this.A;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        int i5 = 1;
        Object obj3 = this.D;
        int iIntValue = 0;
        Integer num3 = null;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    Integer num4 = ((ec5) obj3).b;
                    Integer num5 = num4 != null ? new Integer(num4.intValue() / 10) : null;
                    t8Var = (t8) obj2;
                    if (!z || num5 == null) {
                        t8Var2 = t8Var;
                        i5 = 0;
                    } else {
                        k7 k7Var = t8Var.e;
                        this.B = num5;
                        this.z = t8Var;
                        this.x = true;
                        Object objM0 = leg.M0(this, new a7(i4, objArr == true ? 1 : 0, (byte) 13), k7Var.a, true, false);
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                        obj = objM0;
                        num = num5;
                        t8Var2 = t8Var;
                    }
                    x7 x7Var = t8.h;
                    t8Var2.getClass();
                    return new Integer(i5);
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t8Var2 = this.z;
                num = (Integer) this.B;
                d26.N(obj);
                Iterable iterable = (Iterable) obj;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    i = 0;
                } else {
                    Iterator it4 = iterable.iterator();
                    i = 0;
                    while (it4.hasNext()) {
                        int iIntValue2 = ((Number) it4.next()).intValue() / 10;
                        if (num != null && iIntValue2 == num.intValue() && (i = i + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                }
                if (i != 1) {
                    t8Var = t8Var2;
                    t8Var2 = t8Var;
                    i5 = 0;
                }
                x7 x7Var2 = t8.h;
                t8Var2.getClass();
                return new Integer(i5);
            default:
                z8 z8Var = (z8) obj3;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                if (z) {
                    collection = ((dd3) this.B).b;
                    if (collection == null) {
                        this.x = true;
                        x7 x7Var3 = t8.h;
                        obj = this.z.d(i4, this, (String) obj2);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    collection = mp4.q;
                }
                if (collection != null || !collection.isEmpty()) {
                    it = collection.iterator();
                    while (it.hasNext()) {
                        w8Var = (w8) z8Var;
                        if (e77.i(((uf8) it.next()).a, w8Var.a)) {
                            it2 = collection.iterator();
                            if (!it2.hasNext()) {
                                w46.b();
                                return null;
                            }
                            i2 = ((uf8) it2.next()).b;
                            while (it2.hasNext()) {
                                i3 = ((uf8) it2.next()).b;
                                if (i2 < i3) {
                                    i2 = i3;
                                }
                            }
                            arrayList = new ArrayList();
                            for (Object obj4 : collection) {
                                if (!e77.i(((uf8) obj4).a, w8Var.a)) {
                                    arrayList.add(obj4);
                                }
                            }
                            it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                num2 = new Integer(((uf8) it3.next()).b);
                                while (true) {
                                    num3 = num2;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            num2 = new Integer(((uf8) it3.next()).b);
                                            if (num3.compareTo(num2) < 0) {
                                            }
                                        }
                                    }
                                }
                            }
                            iIntValue = i2 - (num3 != null ? num3.intValue() : 0);
                        }
                    }
                }
                return new Integer(iIntValue);
                collection = (List) obj;
                if (collection != null) {
                    it = collection.iterator();
                    while (it.hasNext()) {
                        w8Var = (w8) z8Var;
                        if (e77.i(((uf8) it.next()).a, w8Var.a)) {
                            it2 = collection.iterator();
                            if (!it2.hasNext()) {
                                w46.b();
                                return null;
                            }
                            i2 = ((uf8) it2.next()).b;
                            while (it2.hasNext()) {
                                i3 = ((uf8) it2.next()).b;
                                if (i2 < i3) {
                                    i2 = i3;
                                }
                            }
                            arrayList = new ArrayList();
                            while (r12.hasNext()) {
                                if (!e77.i(((uf8) obj4).a, w8Var.a)) {
                                    arrayList.add(obj4);
                                }
                            }
                            it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                num2 = new Integer(((uf8) it3.next()).b);
                                while (true) {
                                    num3 = num2;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            num2 = new Integer(((uf8) it3.next()).b);
                                            if (num3.compareTo(num2) < 0) {
                                            }
                                        }
                                    }
                                }
                            }
                            iIntValue = i2 - (num3 != null ? num3.intValue() : 0);
                        }
                    }
                } else {
                    it = collection.iterator();
                    while (it.hasNext()) {
                        w8Var = (w8) z8Var;
                        if (e77.i(((uf8) it.next()).a, w8Var.a)) {
                            it2 = collection.iterator();
                            if (!it2.hasNext()) {
                                w46.b();
                                return null;
                            }
                            i2 = ((uf8) it2.next()).b;
                            while (it2.hasNext()) {
                                i3 = ((uf8) it2.next()).b;
                                if (i2 < i3) {
                                    i2 = i3;
                                }
                            }
                            arrayList = new ArrayList();
                            while (r12.hasNext()) {
                                if (!e77.i(((uf8) obj4).a, w8Var.a)) {
                                    arrayList.add(obj4);
                                }
                            }
                            it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                num2 = new Integer(((uf8) it3.next()).b);
                                while (true) {
                                    num3 = num2;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            num2 = new Integer(((uf8) it3.next()).b);
                                            if (num3.compareTo(num2) < 0) {
                                            }
                                        }
                                    }
                                }
                            }
                            iIntValue = i2 - (num3 != null ? num3.intValue() : 0);
                        }
                    }
                }
                return new Integer(iIntValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(ec5 ec5Var, t8 t8Var, boolean z, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.D = ec5Var;
        this.C = t8Var;
        this.y = z;
        this.A = i;
    }
}
