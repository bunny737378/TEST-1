package defpackage;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class hr4 {
    public static final String a = df8.g("EnqueueRunnable");

    public static final void a(ubk ubkVar) {
        boolean z;
        gck gckVar = ubkVar.a;
        HashSet hashSet = new HashSet();
        hashSet.addAll(ubkVar.e);
        HashSet hashSetB = ubk.b(ubkVar);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(ubkVar.e);
                z = false;
                break;
            } else if (hashSetB.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        if (z) {
            fn2.e(ubkVar, ")", "WorkContinuation has cycles (");
            return;
        }
        gckVar.getClass();
        n33 n33Var = gckVar.b;
        WorkDatabase workDatabase = gckVar.c;
        workDatabase.getClass();
        workDatabase.b();
        try {
            n33Var.getClass();
            qgl.t(workDatabase, n33Var, ubkVar);
            boolean zB = b(ubkVar);
            workDatabase.p();
            workDatabase.l();
            if (zB) {
                pod.b(n33Var, workDatabase, gckVar.e);
            }
        } catch (Throwable th) {
            workDatabase.l();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01d5  */
    public static boolean b(ubk ubkVar) {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArr;
        boolean z4;
        WorkDatabase workDatabase;
        String[] strArr2;
        boolean z5;
        boolean z6;
        boolean z7;
        ubk ubkVar2 = ubkVar;
        HashSet hashSetB = ubk.b(ubkVar2);
        gck gckVar = ubkVar2.a;
        gckVar.getClass();
        List list = ubkVar2.d;
        list.getClass();
        int i = 0;
        String[] strArr3 = (String[]) hashSetB.toArray(new String[0]);
        String str = ubkVar2.b;
        y05 y05Var = ubkVar2.c;
        y05Var.getClass();
        gckVar.b.getClass();
        gckVar.d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase2 = gckVar.c;
        workDatabase2.getClass();
        boolean z8 = strArr3.length == 0;
        boolean z9 = !z8;
        dck dckVar = dck.u;
        dck dckVar2 = dck.x;
        dck dckVar3 = dck.v;
        if (!z8) {
            int length = strArr3.length;
            z2 = false;
            z3 = false;
            z = true;
            while (true) {
                strArr = strArr3;
                if (i < length) {
                    String str2 = strArr[i];
                    List list2 = list;
                    bdk bdkVarE = workDatabase2.w().e(str2);
                    if (bdkVarE == null) {
                        df8.e().c(a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    } else {
                        dck dckVar4 = bdkVarE.b;
                        z &= dckVar4 == dckVar;
                        if (dckVar4 == dckVar3) {
                            z3 = true;
                        } else if (dckVar4 == dckVar2) {
                            z2 = true;
                        }
                        i++;
                        strArr3 = strArr;
                        list = list2;
                    }
                }
                z7 = false;
                z6 = true;
                ubkVar2.g = z6;
                return z7;
            }
        }
        z = true;
        z2 = false;
        z3 = false;
        strArr = strArr3;
        List<yck> list3 = list;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        dck dckVar5 = dck.q;
        if (zIsEmpty || !z8) {
            z4 = zIsEmpty;
            workDatabase = workDatabase2;
            strArr2 = strArr;
            z5 = false;
        } else {
            gdk gdkVarW = workDatabase2.w();
            str.getClass();
            List listF = gdkVarW.f(str);
            if (listF.isEmpty()) {
                z4 = zIsEmpty;
                workDatabase = workDatabase2;
                strArr2 = strArr;
            } else {
                y05 y05Var2 = y05.u;
                y05 y05Var3 = y05.v;
                if (y05Var == y05Var2 || y05Var == y05Var3) {
                    f14 f14VarR = workDatabase2.r();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listF.iterator();
                    while (it.hasNext()) {
                        boolean z10 = zIsEmpty;
                        zck zckVar = (zck) it.next();
                        Iterator it2 = it;
                        String str3 = zckVar.a;
                        f14VarR.getClass();
                        str3.getClass();
                        WorkDatabase workDatabase3 = workDatabase2;
                        f14 f14Var = f14VarR;
                        if (!((Boolean) bki.P(f14VarR.a, true, false, new e60(str3, (byte) 2))).booleanValue()) {
                            dck dckVar6 = zckVar.b;
                            z &= dckVar6 == dckVar;
                            if (dckVar6 == dckVar3) {
                                z3 = true;
                            } else if (dckVar6 == dckVar2) {
                                z2 = true;
                            }
                            arrayList.add(zckVar.a);
                        }
                        it = it2;
                        zIsEmpty = z10;
                        workDatabase2 = workDatabase3;
                        f14VarR = f14Var;
                    }
                    z4 = zIsEmpty;
                    workDatabase = workDatabase2;
                    if (y05Var == y05Var3 && (z2 || z3)) {
                        gdk gdkVarW2 = workDatabase.w();
                        List listF2 = gdkVarW2.f(str);
                        ArrayList arrayList2 = new ArrayList(rl2.t0(listF2, 10));
                        Iterator it3 = listF2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((zck) it3.next()).a);
                        }
                        Iterator it4 = listF2.iterator();
                        while (it4.hasNext()) {
                            gdkVarW2.c(((zck) it4.next()).a);
                        }
                        arrayList = new ArrayList();
                        z2 = false;
                        z3 = false;
                    }
                    strArr2 = (String[]) arrayList.toArray(new String[0]);
                    z9 = strArr2.length > 0;
                } else {
                    if (y05Var == y05.t) {
                        Iterator it5 = listF.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                dck dckVar7 = ((zck) it5.next()).b;
                                if (dckVar7 == dckVar5 || dckVar7 == dck.t) {
                                    z7 = false;
                                    z6 = true;
                                    ubkVar2.g = z6;
                                    return z7;
                                }
                            }
                        }
                    }
                    workDatabase2.getClass();
                    workDatabase2.o(new dy1(workDatabase2, str, gckVar, (byte) 0));
                    gdk gdkVarW3 = workDatabase2.w();
                    Iterator it6 = listF.iterator();
                    while (it6.hasNext()) {
                        gdkVarW3.c(((zck) it6.next()).a);
                    }
                    z4 = zIsEmpty;
                    workDatabase = workDatabase2;
                    strArr2 = strArr;
                    z5 = true;
                }
            }
            z5 = false;
        }
        for (yck yckVar : list3) {
            bdk bdkVar = yckVar.b;
            UUID uuid = yckVar.a;
            if (!z9 || z) {
                bdkVar.n = jCurrentTimeMillis;
            } else if (z3) {
                bdkVar.b = dckVar3;
            } else if (z2) {
                bdkVar.b = dckVar2;
            } else {
                bdkVar.b = dck.w;
            }
            if (bdkVar.b == dckVar5) {
                z5 = true;
            }
            gdk gdkVarW4 = workDatabase.w();
            List list4 = gckVar.e;
            list4.getClass();
            bdk bdkVarQ0 = qgl.q0(list4, bdkVar);
            gdkVarW4.getClass();
            boolean z11 = z5;
            gck gckVar2 = gckVar;
            bki.P(gdkVarW4.a, false, true, new i2b(gdkVarW4, bdkVarQ0, (byte) 25));
            if (z9) {
                int length2 = strArr2.length;
                int i2 = 0;
                while (i2 < length2) {
                    String str4 = strArr2[i2];
                    String string = uuid.toString();
                    string.getClass();
                    c14 c14Var = new c14(string, str4);
                    f14 f14VarR2 = workDatabase.r();
                    f14VarR2.getClass();
                    bki.P(f14VarR2.a, false, true, new ju0((Object) f14VarR2, (Object) c14Var, (byte) 6));
                    i2++;
                    length2 = length2;
                    strArr2 = strArr2;
                }
            }
            String[] strArr4 = strArr2;
            idk idkVarX = workDatabase.x();
            String string2 = uuid.toString();
            string2.getClass();
            idkVarX.a(string2, yckVar.c);
            if (!z4) {
                sck sckVarU = workDatabase.u();
                str.getClass();
                String string3 = uuid.toString();
                string3.getClass();
                rck rckVar = new rck(str, string3);
                sckVarU.getClass();
                bki.P(sckVarU.a, false, true, new i2b(sckVarU, rckVar, (byte) 21));
            }
            z5 = z11;
            gckVar = gckVar2;
            strArr2 = strArr4;
        }
        z6 = true;
        z7 = z5;
        ubkVar2 = ubkVar;
        ubkVar2.g = z6;
        return z7;
    }
}
