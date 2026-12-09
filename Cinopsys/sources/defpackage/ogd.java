package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ogd {
    public final kg2 a;
    public final Context b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kn3 g = new kn3((byte) 3);
    public final LinkedHashSet h = new LinkedHashSet();
    public final LinkedHashSet i = new LinkedHashSet();
    public final ArrayList j = new ArrayList();
    public boolean k = true;
    public boolean l;
    public boolean m;
    public xe8 n;

    public ogd(Context context, Class cls, String str) {
        this.a = r1d.a(cls);
        this.b = context;
        this.c = str;
    }

    public final void a(am9... am9VarArr) {
        for (am9 am9Var : am9VarArr) {
            Integer numValueOf = Integer.valueOf(am9Var.a);
            LinkedHashSet linkedHashSet = this.i;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(am9Var.b));
        }
        for (am9 am9Var2 : (am9[]) Arrays.copyOf(am9VarArr, am9VarArr.length)) {
            this.g.a(am9Var2);
        }
    }

    public final tgd b() {
        String name;
        LinkedHashSet linkedHashSet = this.i;
        boolean zIsEmpty = linkedHashSet.isEmpty();
        LinkedHashSet linkedHashSet2 = this.h;
        if (!zIsEmpty) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                    ds.g(bjb.C(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        if (this.n == null) {
            this.n = new xe8((byte) 23);
        }
        Context context = this.b;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        rgd rgdVar = rgd.q;
        rgd rgdVar2 = (activityManager == null || !activityManager.isLowRamDevice()) ? rgd.t : rgdVar;
        u43 s2aVar = bsf.a;
        String str = this.c;
        if (str != null && rgdVar2 != rgdVar) {
            s2aVar = new s2a();
        }
        u43 u43Var = s2aVar;
        boolean z = this.k;
        boolean z2 = this.l;
        boolean z3 = this.m;
        xe8 xe8Var = this.n;
        if (xe8Var == null) {
            ds.i("Required value was null.");
            return null;
        }
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        kn3 kn3Var = this.g;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.e;
        ArrayList arrayList3 = this.f;
        ArrayList arrayList4 = this.j;
        tp3 tp3Var = new tp3(context, str, kn3Var, arrayList, rgdVar2, z, z2, linkedHashSet2, arrayList2, arrayList3, arrayList4, z3, xe8Var, gx3Var, u43Var);
        Class clsB = this.a.b();
        clsB.getClass();
        Package r0 = clsB.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsB.getCanonicalName();
        canonicalName.getClass();
        final byte b = 1;
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + "." + strConcat, true, clsB.getClassLoader());
            cls.getClass();
            final tgd tgdVar = (tgd) cls.getDeclaredConstructor(null).newInstance(null);
            tgdVar.getClass();
            tgdVar.i = true;
            ygd ygdVarD = tgdVar.d();
            ygdVarD.getClass();
            tgdVar.c = new ngd(tp3Var, ygdVarD, new hi1(2, tgdVar, v7h.class, "withTransactionContext", "withTransactionContext(Landroidx/room3/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 5));
            tgdVar.d = tgdVar.c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set setF = tgdVar.f();
            int size = arrayList4.size();
            boolean[] zArr = new boolean[size];
            Iterator it2 = setF.iterator();
            while (true) {
                int i = -1;
                if (!it2.hasNext()) {
                    int size2 = arrayList4.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i2 = size2 - 1;
                            if (size2 >= size || !zArr[size2]) {
                                ds.i("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                return null;
                            }
                            if (i2 < 0) {
                                break;
                            }
                            size2 = i2;
                        }
                    }
                    for (am9 am9Var : tgdVar.b(linkedHashMap)) {
                        if (!wj7.x(kn3Var, am9Var.a, am9Var.b)) {
                            kn3Var.a(am9Var);
                        }
                    }
                    ul8.g0(tgdVar.g(), tp3Var.i, new hl7((byte) 11), new u3d((byte) 5), new ut5() { // from class: vgd
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            tgd tgdVar2 = tgdVar;
                            kg2 kg2Var = (kg2) obj;
                            switch (b2) {
                                case 0:
                                    kg2Var.getClass();
                                    obj2.getClass();
                                    tgdVar2.h.put(kg2Var, obj2);
                                    break;
                                default:
                                    kg2Var.getClass();
                                    obj2.getClass();
                                    tgdVar2.g.put(kg2Var, obj2);
                                    break;
                            }
                            return woiVar;
                        }
                    });
                    final byte b2 = 0;
                    ul8.g0(tgdVar.h(), tp3Var.j, new hl7((byte) 10), new u3d((byte) 4), new ut5() { // from class: vgd
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            tgd tgdVar2 = tgdVar;
                            kg2 kg2Var = (kg2) obj;
                            switch (b3) {
                                case 0:
                                    kg2Var.getClass();
                                    obj2.getClass();
                                    tgdVar2.h.put(kg2Var, obj2);
                                    break;
                                default:
                                    kg2Var.getClass();
                                    obj2.getClass();
                                    tgdVar2.g.put(kg2Var, obj2);
                                    break;
                            }
                            return woiVar;
                        }
                    });
                    tgdVar.a = bv3.a(gx3Var.O(new ufg((u97) gx3Var.R(akd.H))));
                    wb3 wb3VarR = gx3Var.R(xe8.L);
                    wb3VarR.getClass();
                    tgdVar.b = e77.k((ac3) wb3VarR);
                    return tgdVar;
                }
                kg2 kg2Var = (kg2) it2.next();
                int size3 = arrayList4.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i3 = size3 - 1;
                        if (kg2Var.e(arrayList4.get(size3))) {
                            zArr[size3] = true;
                            i = size3;
                            break;
                        }
                        if (i3 < 0) {
                            break;
                        }
                        size3 = i3;
                    }
                }
                if (i < 0) {
                    ds.g(lra.p("A required auto migration spec (", zr4.H(kg2Var), ") is missing in the database configuration."));
                    return null;
                }
                linkedHashMap.put(kg2Var, arrayList4.get(i));
            }
        } catch (ClassNotFoundException e) {
            fn2.h(bjb.q("Cannot find implementation for ", clsB.getCanonicalName(), ". ", strConcat, " does not exist. Is Room annotation processor correctly configured?"), e);
            return null;
        } catch (IllegalAccessException e2) {
            fn2.h(bjb.p("Cannot access the constructor ", clsB.getCanonicalName()), e2);
            return null;
        } catch (InstantiationException e3) {
            fn2.h(bjb.p("Failed to create an instance of ", clsB.getCanonicalName()), e3);
            return null;
        }
    }
}
