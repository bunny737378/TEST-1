package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cu4 extends ojg implements ut5 {
    public final /* synthetic */ List A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cu4(String str, String str2, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = list;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((cu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 1:
                ((cu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 2:
                ((cu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 3:
                return ((cu4) v(ja3Var, bjdVar)).x(woiVar);
            case 4:
                ((cu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 5:
                ((cu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                ((cu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                cu4 cu4Var = new cu4(this.y, this.z, this.A, ja3Var, (byte) 0);
                cu4Var.x = obj;
                return cu4Var;
            case 1:
                cu4 cu4Var2 = new cu4(this.y, this.z, this.A, ja3Var, (byte) 1);
                cu4Var2.x = obj;
                return cu4Var2;
            case 2:
                cu4 cu4Var3 = new cu4(this.y, this.z, this.A, ja3Var, (byte) 2);
                cu4Var3.x = obj;
                return cu4Var3;
            case 3:
                cu4 cu4Var4 = new cu4(this.y, this.z, this.A, ja3Var, (byte) 3);
                cu4Var4.x = obj;
                return cu4Var4;
            case 4:
                cu4 cu4Var5 = new cu4(this.y, this.z, this.A, ja3Var, (byte) 4);
                cu4Var5.x = obj;
                return cu4Var5;
            case 5:
                cu4 cu4Var6 = new cu4(this.y, this.z, this.A, ja3Var, (byte) 5);
                cu4Var6.x = obj;
                return cu4Var6;
            default:
                cu4 cu4Var7 = new cu4(this.y, this.z, this.A, ja3Var, (byte) 6);
                cu4Var7.x = obj;
                return cu4Var7;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.A;
        int i = 2;
        String str = this.z;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str2);
                try {
                    jjdVarF0.A(1, str);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jjdVarF0.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0(str2);
                try {
                    jjdVarF1.A(1, str);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jjdVarF1.A(i, (String) it2.next());
                        i++;
                    }
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0(str2);
                try {
                    jjdVarF2.A(1, str);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        jjdVarF2.A(i, (String) it3.next());
                        i++;
                    }
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0(str2);
                try {
                    jjdVarF3.A(1, str);
                    Iterator it4 = list.iterator();
                    int i2 = 2;
                    while (it4.hasNext()) {
                        jjdVarF3.A(i2, (String) it4.next());
                        i2++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList.add(new c1f((int) jjdVarF3.getLong(1), (int) jjdVarF3.getLong(2), (int) jjdVarF3.getLong(3), jjdVarF3.L(0)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                d26.N(obj);
                jjd jjdVarF4 = bjdVar.f0(str2);
                try {
                    jjdVarF4.A(1, str);
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        jjdVarF4.A(i, (String) it5.next());
                        i++;
                    }
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case 5:
                d26.N(obj);
                jjd jjdVarF5 = bjdVar.f0(str2);
                try {
                    if (str == null) {
                        jjdVarF5.j(1);
                    } else {
                        jjdVarF5.A(1, str);
                    }
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        jjdVarF5.e(i, ((Number) it6.next()).longValue());
                        i++;
                    }
                    jjdVarF5.Z();
                    jjdVarF5.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF5.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF6 = bjdVar.f0(str2);
                try {
                    if (str == null) {
                        jjdVarF6.j(1);
                    } else {
                        jjdVarF6.A(1, str);
                    }
                    Iterator it7 = list.iterator();
                    while (it7.hasNext()) {
                        jjdVarF6.e(i, ((Number) it7.next()).longValue());
                        i++;
                    }
                    jjdVarF6.Z();
                    jjdVarF6.close();
                    return woiVar;
                } catch (Throwable th2) {
                    jjdVarF6.close();
                    throw th2;
                }
        }
    }
}
