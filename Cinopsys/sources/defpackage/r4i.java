package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class r4i extends ojg implements vt5 {
    public final /* synthetic */ k60 A;
    public final /* synthetic */ boolean B;
    public byte w;
    public /* synthetic */ t8e x;
    public /* synthetic */ ip6 y;
    public final /* synthetic */ ryh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4i(ryh ryhVar, k60 k60Var, boolean z, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = ryhVar;
        this.A = k60Var;
        this.B = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        k60 k60Var = this.A;
        boolean z = this.B;
        r4i r4iVar = new r4i(this.z, k60Var, z, (ja3) obj3);
        r4iVar.x = (t8e) obj;
        r4iVar.y = (ip6) obj2;
        return r4iVar.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:51:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x013c A[RETURN] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objA;
        ln6 ln6Var;
        Object objA2;
        t8e t8eVar = this.x;
        ip6 ip6Var = this.y;
        byte b = this.w;
        k60 k60Var = this.A;
        ryh ryhVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                d26.N(obj);
                if (!e77.i(ip6Var.b, qo6.b)) {
                    this.x = t8eVar;
                    this.y = ip6Var;
                    this.w = (byte) 1;
                    if (ryhVar.b(k60Var, this) != jc3Var) {
                        this.x = null;
                        this.y = null;
                        this.w = (byte) 2;
                        objA = t8eVar.q.a(ip6Var, this);
                        if (objA != jc3Var) {
                            return objA;
                        }
                    }
                } else if (this.B) {
                    ai2 ai2Var = v4i.a;
                    List listO = ip6Var.c.o("Cache-Control");
                    if (listO == null) {
                        listO = mp4.q;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listO.iterator();
                    while (true) {
                        int i = 0;
                        if (it.hasNext()) {
                            vl2.x0(arrayList, xcg.l1((String) it.next(), new char[]{','}, 6));
                        } else {
                            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                String lowerCase = xcg.y1((String) obj2).toString().toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                arrayList2.add(lowerCase);
                            }
                            if (!arrayList2.isEmpty()) {
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        Object obj3 = arrayList2.get(i);
                                        i++;
                                        String str = (String) obj3;
                                        if (e77.i(str, "no-cache") || e77.i(str, "no-store")) {
                                        }
                                    }
                                    this.x = t8eVar;
                                    this.y = ip6Var;
                                    this.w = (byte) 5;
                                    if (ryhVar.a(k60Var, this) != jc3Var) {
                                        this.x = null;
                                        this.y = null;
                                        this.w = (byte) 6;
                                        objA2 = t8eVar.q.a(ip6Var, this);
                                        if (objA2 != jc3Var) {
                                            return objA2;
                                        }
                                    }
                                }
                            }
                            ip6 ip6Var2 = new ip6();
                            ip6Var2.b(ip6Var);
                            ip6Var2.c.w("Cache-Control", "only-if-cached");
                            this.x = t8eVar;
                            this.y = ip6Var;
                            this.w = (byte) 3;
                            obj = t8eVar.q.a(ip6Var2, this);
                            if (obj != jc3Var) {
                                ln6Var = (ln6) obj;
                                if (!e77.i(ln6Var.d().e(), qq6.A)) {
                                    return ln6Var;
                                }
                                this.x = t8eVar;
                                this.y = ip6Var;
                                this.w = (byte) 4;
                                if (lg1.a(ln6Var, this) != jc3Var) {
                                    this.x = t8eVar;
                                    this.y = ip6Var;
                                    this.w = (byte) 5;
                                    if (ryhVar.a(k60Var, this) != jc3Var) {
                                        this.x = null;
                                        this.y = null;
                                        this.w = (byte) 6;
                                        objA2 = t8eVar.q.a(ip6Var, this);
                                        if (objA2 != jc3Var) {
                                            return objA2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.x = t8eVar;
                    this.y = ip6Var;
                    this.w = (byte) 5;
                    if (ryhVar.a(k60Var, this) != jc3Var) {
                        this.x = null;
                        this.y = null;
                        this.w = (byte) 6;
                        objA2 = t8eVar.q.a(ip6Var, this);
                        if (objA2 != jc3Var) {
                            return objA2;
                        }
                    }
                }
                return jc3Var;
            case 1:
                d26.N(obj);
                this.x = null;
                this.y = null;
                this.w = (byte) 2;
                objA = t8eVar.q.a(ip6Var, this);
                if (objA != jc3Var) {
                    return objA;
                }
                return jc3Var;
            case 2:
            case 6:
                d26.N(obj);
                return obj;
            case 3:
                d26.N(obj);
                ln6Var = (ln6) obj;
                if (!e77.i(ln6Var.d().e(), qq6.A)) {
                    return ln6Var;
                }
                this.x = t8eVar;
                this.y = ip6Var;
                this.w = (byte) 4;
                if (lg1.a(ln6Var, this) != jc3Var) {
                    this.x = t8eVar;
                    this.y = ip6Var;
                    this.w = (byte) 5;
                    if (ryhVar.a(k60Var, this) != jc3Var) {
                        this.x = null;
                        this.y = null;
                        this.w = (byte) 6;
                        objA2 = t8eVar.q.a(ip6Var, this);
                        if (objA2 != jc3Var) {
                            return objA2;
                        }
                    }
                }
                return jc3Var;
            case 4:
                d26.N(obj);
                this.x = t8eVar;
                this.y = ip6Var;
                this.w = (byte) 5;
                if (ryhVar.a(k60Var, this) != jc3Var) {
                    this.x = null;
                    this.y = null;
                    this.w = (byte) 6;
                    objA2 = t8eVar.q.a(ip6Var, this);
                    if (objA2 != jc3Var) {
                        return objA2;
                    }
                }
                return jc3Var;
            case 5:
                d26.N(obj);
                this.x = null;
                this.y = null;
                this.w = (byte) 6;
                objA2 = t8eVar.q.a(ip6Var, this);
                if (objA2 != jc3Var) {
                    return jc3Var;
                }
                return objA2;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
