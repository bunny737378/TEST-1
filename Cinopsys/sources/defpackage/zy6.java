package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class zy6 extends ojg implements ut5 {
    public ArrayList A;
    public boolean B;
    public byte C;
    public /* synthetic */ Object D;
    public final /* synthetic */ gng E;
    public final /* synthetic */ fz6 F;
    public final /* synthetic */ boolean G;
    public ArrayList w;
    public ArrayList x;
    public ArrayList y;
    public az3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy6(gng gngVar, fz6 fz6Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = gngVar;
        this.F = fz6Var;
        this.G = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zy6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        zy6 zy6Var = new zy6(this.E, this.F, this.G, ja3Var);
        zy6Var.D = obj;
        return zy6Var;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0210  */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5, types: [az3, java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [az3, java.lang.Object, java.util.ArrayList] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        ArrayList arrayListV;
        boolean z;
        ArrayList arrayList;
        Object objD;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ?? r6;
        boolean z3;
        az3 az3VarC;
        Object objC;
        az3 az3Var;
        ArrayList arrayList4;
        boolean z4;
        Object objT;
        boolean z5;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ?? r7;
        Object objT2;
        ArrayList arrayList7;
        hc3 hc3Var = (hc3) this.D;
        byte b = this.C;
        fz6 fz6Var = this.F;
        gng gngVar = this.E;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                z2 = this.B;
                ArrayList arrayList8 = this.y;
                ArrayList arrayList9 = this.x;
                arrayList3 = this.w;
                d26.N(obj);
                arrayList = arrayList9;
                arrayList2 = arrayList8;
                objD = obj;
            } else {
                if (b == 2) {
                    z4 = this.B;
                    arrayListV = this.A;
                    az3Var = this.z;
                    ArrayList arrayList10 = this.x;
                    arrayList4 = this.w;
                    d26.N(obj);
                    objC = obj;
                    arrayList = arrayList10;
                    r6 = 0;
                    arrayListV.addAll((Collection) objC);
                    this.D = r6;
                    this.w = arrayList4;
                    this.x = arrayList;
                    this.y = r6;
                    this.z = r6;
                    this.A = arrayList4;
                    this.B = z4;
                    this.C = (byte) 3;
                    objT = az3Var.T(this);
                    if (objT != jc3Var) {
                        z5 = z4;
                        arrayList5 = arrayList4;
                        arrayList6 = arrayList;
                        r7 = r6;
                        arrayList4.addAll((Collection) objT);
                        this.D = r7;
                        this.w = arrayList5;
                        this.x = r7;
                        this.y = r7;
                        this.z = r7;
                        this.A = arrayList5;
                        this.B = z5;
                        this.C = (byte) 4;
                        objT2 = jn4.t(arrayList6, this);
                        if (objT2 != jc3Var) {
                            arrayList7 = arrayList5;
                        }
                    }
                    return jc3Var;
                }
                if (b == 3) {
                    boolean z6 = this.B;
                    ArrayList arrayList11 = this.A;
                    arrayList6 = this.x;
                    ArrayList arrayList12 = this.w;
                    d26.N(obj);
                    z5 = z6;
                    arrayList4 = arrayList11;
                    arrayList5 = arrayList12;
                    r7 = 0;
                    objT = obj;
                    arrayList4.addAll((Collection) objT);
                    this.D = r7;
                    this.w = arrayList5;
                    this.x = r7;
                    this.y = r7;
                    this.z = r7;
                    this.A = arrayList5;
                    this.B = z5;
                    this.C = (byte) 4;
                    objT2 = jn4.t(arrayList6, this);
                    if (objT2 != jc3Var) {
                        arrayList7 = arrayList5;
                    }
                    return jc3Var;
                }
                if (b != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ArrayList arrayList13 = this.A;
                ArrayList arrayList14 = this.w;
                d26.N(obj);
                arrayList7 = arrayList13;
                arrayList5 = arrayList14;
                objT2 = obj;
            }
            arrayList7.addAll((Collection) objT2);
            return arrayList5;
        }
        arrayListV = tb2.v(obj);
        z = (!gngVar.l || gngVar.d || gngVar.f) ? false : true;
        arrayList = new ArrayList();
        boolean z7 = gngVar.m;
        boolean z8 = this.G;
        if (z7) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 4), 3));
        }
        if (gngVar.n) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 5), 3));
        }
        if (gngVar.p) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 6), 3));
        }
        if (gngVar.q) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 7), 3));
        }
        if (gngVar.r) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 8), 3));
        }
        if (gngVar.s) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 9), 3));
        }
        if (gngVar.t) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 10), 3));
        }
        if (gngVar.u) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 11), 3));
        }
        if (gngVar.v) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 12), 3));
        }
        if (gngVar.w) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 0), 3));
        }
        if (gngVar.o) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 1), 3));
        }
        if (gngVar.x) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 2), 3));
        }
        if (gngVar.y) {
            arrayList.add(i53.c(hc3Var, null, new yy6(fz6Var, gngVar, z8, null, (byte) 3), 3));
        }
        if (z) {
            this.D = hc3Var;
            this.w = arrayListV;
            this.x = arrayList;
            this.y = arrayListV;
            this.B = z;
            this.C = (byte) 1;
            objD = fz6Var.d(skg.D, gngVar, z8, this);
            if (objD != jc3Var) {
                arrayList2 = arrayListV;
                arrayList3 = arrayList2;
                z2 = z;
            }
        } else {
            r6 = 0;
            z3 = z;
            az3 az3VarC2 = i53.c(hc3Var, null, new pm3(gngVar, fz6Var, this.G, z3, (ja3) null, (byte) 1), 3);
            az3VarC = i53.c(hc3Var, null, new pm3(gngVar, fz6Var, this.G, z3, (ja3) null, (byte) 2), 3);
            this.D = null;
            this.w = arrayListV;
            this.x = arrayList;
            this.y = null;
            this.z = az3VarC;
            this.A = arrayListV;
            this.B = z3;
            this.C = (byte) 2;
            objC = az3VarC2.C(this);
            if (objC != jc3Var) {
                az3Var = az3VarC;
                arrayList4 = arrayListV;
                z4 = z3;
                arrayListV.addAll((Collection) objC);
                this.D = r6;
                this.w = arrayList4;
                this.x = arrayList;
                this.y = r6;
                this.z = r6;
                this.A = arrayList4;
                this.B = z4;
                this.C = (byte) 3;
                objT = az3Var.T(this);
                if (objT != jc3Var) {
                    z5 = z4;
                    arrayList5 = arrayList4;
                    arrayList6 = arrayList;
                    r7 = r6;
                    arrayList4.addAll((Collection) objT);
                    this.D = r7;
                    this.w = arrayList5;
                    this.x = r7;
                    this.y = r7;
                    this.z = r7;
                    this.A = arrayList5;
                    this.B = z5;
                    this.C = (byte) 4;
                    objT2 = jn4.t(arrayList6, this);
                    if (objT2 != jc3Var) {
                        arrayList7 = arrayList5;
                        arrayList7.addAll((Collection) objT2);
                        return arrayList5;
                    }
                }
            }
        }
        return jc3Var;
        arrayList2.add(objD);
        z = z2;
        arrayListV = arrayList3;
        r6 = 0;
        z3 = z;
        az3 az3VarC3 = i53.c(hc3Var, null, new pm3(gngVar, fz6Var, this.G, z3, (ja3) null, (byte) 1), 3);
        az3VarC = i53.c(hc3Var, null, new pm3(gngVar, fz6Var, this.G, z3, (ja3) null, (byte) 2), 3);
        this.D = null;
        this.w = arrayListV;
        this.x = arrayList;
        this.y = null;
        this.z = az3VarC;
        this.A = arrayListV;
        this.B = z3;
        this.C = (byte) 2;
        objC = az3VarC3.C(this);
        if (objC != jc3Var) {
            az3Var = az3VarC;
            arrayList4 = arrayListV;
            z4 = z3;
            arrayListV.addAll((Collection) objC);
            this.D = r6;
            this.w = arrayList4;
            this.x = arrayList;
            this.y = r6;
            this.z = r6;
            this.A = arrayList4;
            this.B = z4;
            this.C = (byte) 3;
            objT = az3Var.T(this);
            if (objT != jc3Var) {
                z5 = z4;
                arrayList5 = arrayList4;
                arrayList6 = arrayList;
                r7 = r6;
                arrayList4.addAll((Collection) objT);
                this.D = r7;
                this.w = arrayList5;
                this.x = r7;
                this.y = r7;
                this.z = r7;
                this.A = arrayList5;
                this.B = z5;
                this.C = (byte) 4;
                objT2 = jn4.t(arrayList6, this);
                if (objT2 != jc3Var) {
                    arrayList7 = arrayList5;
                    arrayList7.addAll((Collection) objT2);
                    return arrayList5;
                }
            }
        }
        return jc3Var;
    }
}
