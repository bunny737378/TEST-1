package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nu implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;

    public /* synthetic */ nu(ArrayList arrayList, byte b) {
        this.q = b;
        this.t = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean z;
        byte b = this.q;
        byte b2 = 9;
        final byte b3 = 0;
        int i = 0;
        woi woiVar = woi.a;
        final byte b4 = 1;
        final ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                kib kibVar = (kib) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    kib.m(kibVar, (lib) arrayList.get(i2), 0, 0);
                }
                return woiVar;
            case 1:
                kib kibVar2 = (kib) obj;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    kib.m(kibVar2, (lib) arrayList.get(i3), 0, 0);
                }
                return woiVar;
            case 2:
                hod hodVar = (hod) obj;
                hodVar.getClass();
                if (!arrayList.isEmpty()) {
                    final float f = 54.0f;
                    hod.g(hodVar, hodVar.a.b, 0.0f, null, new gt5() { // from class: e32
                        @Override // defpackage.gt5
                        public final Object j(Object obj2) {
                            byte b5 = b3;
                            woi woiVar2 = woi.a;
                            int i4 = 0;
                            float f2 = f;
                            ArrayList arrayList2 = arrayList;
                            god godVar = (god) obj2;
                            switch (b5) {
                                case 0:
                                    godVar.getClass();
                                    int size3 = arrayList2.size();
                                    while (i4 < size3) {
                                        Object obj3 = arrayList2.get(i4);
                                        i4++;
                                        float fIntValue = ((Number) obj3).intValue();
                                        float f3 = (fIntValue * 11.5f) + 50.0f;
                                        float f4 = f2 - 10.0f;
                                        godVar.e(f3 - 7.5f, f4);
                                        godVar.d(7.5f + f3, f4);
                                        godVar.d((7.8f * fIntValue) + f3, f2 - 2.6f);
                                        godVar.d(f3 - (fIntValue * 6.8f), f2 - 1.8f);
                                        godVar.m();
                                    }
                                    break;
                                default:
                                    godVar.getClass();
                                    int size4 = arrayList2.size();
                                    while (i4 < size4) {
                                        Object obj4 = arrayList2.get(i4);
                                        i4++;
                                        float fIntValue2 = ((Number) obj4).intValue();
                                        float f5 = (fIntValue2 * 11.5f) + 50.0f;
                                        godVar.e(f5 - (6.4f * fIntValue2), f2 - 1.9f);
                                        godVar.d((7.0f * fIntValue2) + f5, f2 - 2.4f);
                                        godVar.d((fIntValue2 * 8.4f) + f5, f2 - 3.6f);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, 6);
                    hod.x(hodVar, -15068128, 1.7f, 0.0f, null, new gt5() { // from class: e32
                        @Override // defpackage.gt5
                        public final Object j(Object obj2) {
                            byte b5 = b4;
                            woi woiVar2 = woi.a;
                            int i4 = 0;
                            float f2 = f;
                            ArrayList arrayList2 = arrayList;
                            god godVar = (god) obj2;
                            switch (b5) {
                                case 0:
                                    godVar.getClass();
                                    int size3 = arrayList2.size();
                                    while (i4 < size3) {
                                        Object obj3 = arrayList2.get(i4);
                                        i4++;
                                        float fIntValue = ((Number) obj3).intValue();
                                        float f3 = (fIntValue * 11.5f) + 50.0f;
                                        float f4 = f2 - 10.0f;
                                        godVar.e(f3 - 7.5f, f4);
                                        godVar.d(7.5f + f3, f4);
                                        godVar.d((7.8f * fIntValue) + f3, f2 - 2.6f);
                                        godVar.d(f3 - (fIntValue * 6.8f), f2 - 1.8f);
                                        godVar.m();
                                    }
                                    break;
                                default:
                                    godVar.getClass();
                                    int size4 = arrayList2.size();
                                    while (i4 < size4) {
                                        Object obj4 = arrayList2.get(i4);
                                        i4++;
                                        float fIntValue2 = ((Number) obj4).intValue();
                                        float f5 = (fIntValue2 * 11.5f) + 50.0f;
                                        godVar.e(f5 - (6.4f * fIntValue2), f2 - 1.9f);
                                        godVar.d((7.0f * fIntValue2) + f5, f2 - 2.4f);
                                        godVar.d((fIntValue2 * 8.4f) + f5, f2 - 3.6f);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, 12);
                }
                return woiVar;
            case 3:
                god godVar = (god) obj;
                godVar.getClass();
                int size3 = arrayList.size();
                while (b3 < size3) {
                    hz1.Q(godVar, (float[]) arrayList.get(b3), 2.0f);
                    b3++;
                }
                return woiVar;
            case 4:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float[] fArr = (float[]) arrayList.get(1);
                godVar2.e(36.2f, 104.0f);
                godVar2.d(38.6f, 92.0f);
                godVar2.d(41.0f, 83.0f);
                b3.u(godVar2, 36.0f, 88.0f, 31.0f, 104.0f);
                godVar2.e(73.0f, 79.0f);
                godVar2.d(83.0f, 85.0f);
                godVar2.d(fArr[6] + 0.6f, fArr[7]);
                godVar2.d(fArr[8] + 1.0f, fArr[9]);
                b3.u(godVar2, 78.0f, 104.0f, 70.0f, 90.0f);
                return woiVar;
            case 5:
                god godVar3 = (god) obj;
                godVar3.getClass();
                int size4 = arrayList.size();
                while (i < size4) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    hz1.Q(godVar3, (float[]) obj2, 2.0f);
                }
                return woiVar;
            case 6:
                ym9 ym9Var = (ym9) obj;
                ym9Var.getClass();
                ArrayList arrayList2 = this.t;
                if (arrayList2.isEmpty()) {
                    z = true;
                } else {
                    int size5 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size5) {
                        Object obj3 = arrayList2.get(i4);
                        i4++;
                        if (((rm9) obj3).d != null) {
                            z = false;
                        }
                    }
                    z = true;
                }
                return ym9.b(ym9Var, null, false, null, null, null, null, null, null, null, false, arrayList2, z, null, 7602175);
            case 7:
                ym9 ym9Var2 = (ym9) obj;
                ym9Var2.getClass();
                return ym9.b(ym9Var2, null, false, null, null, null, null, null, null, null, false, this.t, false, null, 8126463);
            case 8:
                ym9 ym9Var3 = (ym9) obj;
                ym9Var3.getClass();
                return ym9.b(ym9Var3, null, false, null, null, null, null, null, null, null, true, this.t, false, null, 7995391);
            case 9:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(arrayList.size(), new dbc(new ysc(b2), arrayList, (byte) 12), new vw(arrayList, (byte) 6), new cz2(802480018, true, new zuc(arrayList, b4)));
                return woiVar;
            case 10:
                return Boolean.valueOf(ql2.w1(arrayList).contains(Long.valueOf(((lv4) obj).a)));
            case 11:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(new le0(yqf.Companion.serializer()), arrayList));
                return woiVar;
            case 12:
                kib kibVar3 = (kib) obj;
                int size6 = arrayList.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    kibVar3.g((lib) arrayList.get(i5), 0, 0, 0.0f);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                z0g z0gVar = (z0g) obj;
                z0gVar.getClass();
                return z0g.a(z0gVar, false, false, ayc.h0(arrayList), false, null, 32);
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return Integer.valueOf((((yv1) arrayList.get(iIntValue)).a * 100) + ((yv1) arrayList.get(iIntValue)).b);
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                return Integer.valueOf((((yv1) arrayList.get(iIntValue2)).a * 100) + ((yv1) arrayList.get(iIntValue2)).b);
        }
    }
}
