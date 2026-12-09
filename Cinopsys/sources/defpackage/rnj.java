package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class rnj {
    public final erj a;
    public final mrj b;
    public final gqj c;
    public final j4e d;
    public final x58 e;
    public final guj f;
    public final ya8 g;
    public final ob8 h;
    public final ef8 i;

    public rnj(erj erjVar, mrj mrjVar, gqj gqjVar, j4e j4eVar, x58 x58Var, guj gujVar, ya8 ya8Var, ob8 ob8Var) {
        erjVar.getClass();
        mrjVar.getClass();
        gqjVar.getClass();
        j4eVar.getClass();
        x58Var.getClass();
        gujVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        this.a = erjVar;
        this.b = mrjVar;
        this.c = gqjVar;
        this.d = j4eVar;
        this.e = x58Var;
        this.f = gujVar;
        this.g = ya8Var;
        this.h = ob8Var;
        this.i = new ef8("WetrakrListItemOps");
    }

    public static stj h(stj stjVar, stj stjVar2) {
        int iD = stjVar2.d() + stjVar.d();
        int iB = stjVar2.b() + stjVar.b();
        boolean z = true;
        boolean z2 = stjVar.c() || stjVar2.c();
        if (!stjVar.a() && !stjVar2.a()) {
            z = false;
        }
        return new stj(iD, iB, z2, z);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fd, code lost:
    
        if (r1 == r9) goto L45;
     */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00fd -> B:46:0x0100). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.a(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:0: B:48:0x00e9->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        if (r0.d(r1, r3) != r11) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010b, code lost:
    
        if (r0.g(r3, "listItemId unstamped after reconcile", r1) == r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.vtg r18, java.lang.String r19, long r20, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.b(vtg, java.lang.String, long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(List list, long j, String str, la3 la3Var) {
        fnj fnjVar;
        List list2;
        if (la3Var instanceof fnj) {
            fnjVar = (fnj) la3Var;
            int i = fnjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                fnjVar.z = i - Integer.MIN_VALUE;
            } else {
                fnjVar = new fnj(this, la3Var);
            }
        } else {
            fnjVar = new fnj(this, la3Var);
        }
        Object obj = fnjVar.x;
        int i2 = fnjVar.z;
        mrj mrjVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                j = fnjVar.w;
                list = fnjVar.v;
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list2 = fnjVar.v;
                d26.N(obj);
            }
            return new stj(list2.size(), 0, 14);
        }
        d26.N(obj);
        leg.X0(this.i.a, null, str + ": list " + j + " is dynamic, dropping " + list.size(), false);
        fnjVar.v = list;
        fnjVar.w = j;
        fnjVar.z = 1;
        if (mrjVar.b(list, fnjVar) != jc3Var) {
        }
        return jc3Var;
        fnjVar.v = list;
        fnjVar.w = j;
        fnjVar.z = 2;
        if (mrjVar.f(j, fnjVar) != jc3Var) {
            list2 = list;
            return new stj(list2.size(), 0, 14);
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object d(ArrayList arrayList, String str, boolean z, boolean z2, int i, la3 la3Var) {
        gnj gnjVar;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList2 = arrayList;
        boolean z3 = z;
        boolean z4 = z2;
        int i6 = i;
        if (la3Var instanceof gnj) {
            gnjVar = (gnj) la3Var;
            int i7 = gnjVar.B;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                gnjVar.B = i7 - Integer.MIN_VALUE;
            } else {
                gnjVar = new gnj(this, la3Var);
            }
        } else {
            gnjVar = new gnj(this, la3Var);
        }
        Object objC = gnjVar.z;
        int i8 = gnjVar.B;
        mrj mrjVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i8 == 0) {
            d26.N(objC);
            if (z3) {
                utg utgVar = mrjVar.b;
                gnjVar.v = arrayList2;
                gnjVar.w = z3;
                gnjVar.x = z4;
                gnjVar.y = i6;
                gnjVar.B = 2;
                objC = utgVar.c(str, gnjVar);
                if (objC != jc3Var) {
                    if (((Number) objC).intValue() > 0) {
                        gnjVar.v = null;
                        gnjVar.w = z3;
                        gnjVar.x = z4;
                        gnjVar.y = i6;
                        gnjVar.B = 3;
                        if (mrjVar.h(gnjVar, "error_waiting_for_list_creation", arrayList2) != jc3Var) {
                            i5 = i6;
                            return new stj(0, i5, 13);
                        }
                    } else if (z4) {
                        gnjVar.v = arrayList2;
                        gnjVar.w = z3;
                        gnjVar.x = z4;
                        gnjVar.y = i6;
                        gnjVar.B = 4;
                        if (mrjVar.g(gnjVar, "error_list_not_created", arrayList2) != jc3Var) {
                            i4 = i6;
                            return new stj(0, arrayList2.size() + i4, 13);
                        }
                    } else {
                        gnjVar.v = null;
                        gnjVar.w = z3;
                        gnjVar.x = z4;
                        gnjVar.y = i6;
                        gnjVar.B = 5;
                        if (mrjVar.b(arrayList2, gnjVar) != jc3Var) {
                            i3 = i6;
                            return new stj(0, i3, 13);
                        }
                    }
                }
            } else {
                gnjVar.v = null;
                gnjVar.w = z3;
                gnjVar.x = z4;
                gnjVar.y = i6;
                gnjVar.B = 1;
                if (mrjVar.b(arrayList2, gnjVar) != jc3Var) {
                    i2 = i6;
                    return new stj(0, i2, 13);
                }
            }
            return jc3Var;
        }
        if (i8 == 1) {
            i2 = gnjVar.y;
            d26.N(objC);
            return new stj(0, i2, 13);
        }
        if (i8 != 2) {
            if (i8 == 3) {
                i5 = gnjVar.y;
                d26.N(objC);
                return new stj(0, i5, 13);
            }
            if (i8 == 4) {
                i4 = gnjVar.y;
                arrayList2 = gnjVar.v;
                d26.N(objC);
                return new stj(0, arrayList2.size() + i4, 13);
            }
            if (i8 != 5) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = gnjVar.y;
            d26.N(objC);
            return new stj(0, i3, 13);
        }
        int i9 = gnjVar.y;
        boolean z5 = gnjVar.x;
        boolean z6 = gnjVar.w;
        ArrayList arrayList3 = gnjVar.v;
        d26.N(objC);
        i6 = i9;
        arrayList2 = arrayList3;
        z4 = z5;
        z3 = z6;
        if (((Number) objC).intValue() > 0) {
            gnjVar.v = null;
            gnjVar.w = z3;
            gnjVar.x = z4;
            gnjVar.y = i6;
            gnjVar.B = 3;
            if (mrjVar.h(gnjVar, "error_waiting_for_list_creation", arrayList2) != jc3Var) {
                i5 = i6;
                return new stj(0, i5, 13);
            }
        } else if (z4) {
            gnjVar.v = arrayList2;
            gnjVar.w = z3;
            gnjVar.x = z4;
            gnjVar.y = i6;
            gnjVar.B = 4;
            if (mrjVar.g(gnjVar, "error_list_not_created", arrayList2) != jc3Var) {
                i4 = i6;
                return new stj(0, arrayList2.size() + i4, 13);
            }
        } else {
            gnjVar.v = null;
            gnjVar.w = z3;
            gnjVar.x = z4;
            gnjVar.y = i6;
            gnjVar.B = 5;
            if (mrjVar.b(arrayList2, gnjVar) != jc3Var) {
                i3 = i6;
                return new stj(0, i3, 13);
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(List list, anj anjVar, boolean z, la3 la3Var) {
        hnj hnjVar;
        List list2;
        if (la3Var instanceof hnj) {
            hnjVar = (hnj) la3Var;
            int i = hnjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                hnjVar.A = i - Integer.MIN_VALUE;
            } else {
                hnjVar = new hnj(this, la3Var);
            }
        } else {
            hnjVar = new hnj(this, la3Var);
        }
        Object obj = hnjVar.y;
        int i2 = hnjVar.A;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            hnjVar.v = list;
            hnjVar.w = anjVar;
            hnjVar.x = z;
            hnjVar.A = 1;
            if (this.b.b(list, hnjVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            z = hnjVar.x;
            anjVar = hnjVar.w;
            list = hnjVar.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = hnjVar.v;
            d26.N(obj);
        }
        return new stj(0, list2.size(), 13);
        if (!z) {
            return new stj(list.size(), 0, 14);
        }
        String strB = anjVar.b();
        hnjVar.v = list;
        hnjVar.w = null;
        hnjVar.x = z;
        hnjVar.A = 2;
        if (f(hnjVar, strB, list) != obj2) {
            list2 = list;
            return new stj(0, list2.size(), 13);
        }
        return obj2;
    }

    public final Object f(la3 la3Var, String str, List list) {
        wv0 wv0Var = wv0.x;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vtg vtgVar = (vtg) it.next();
            wh9 wh9VarJ = vtgVar.j();
            String strB = vtgVar.b();
            str.getClass();
            wh9VarJ.getClass();
            strB.getClass();
            StringBuilder sbT = tb2.t("ADD_LIST_ITEM:", str, ":", wh9VarJ.name(), ":");
            sbT.append(strB);
            arrayList.add(sbT.toString());
        }
        Object objG = this.d.g(wv0Var, arrayList, la3Var);
        return objG == jc3.q ? objG : woi.a;
    }

    public final z38 g(vtg vtgVar) {
        String strN = vtgVar.n();
        if (strN == null) {
            return null;
        }
        try {
            ha7 ha7Var = this.b.a;
            ha7Var.getClass();
            return (z38) ha7Var.b(z38.Companion.serializer(), strN);
        } catch (o9e e) {
            leg.X0(this.i.a, null, b3.l(vtgVar.g(), "Unreadable list item payload ", ": ", e.getMessage()), false);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object i(long j, la3 la3Var, String str) {
        inj injVar;
        String str2;
        long j2;
        Object objD;
        if (la3Var instanceof inj) {
            injVar = (inj) la3Var;
            int i = injVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                injVar.z = i - Integer.MIN_VALUE;
            } else {
                injVar = new inj(this, la3Var);
            }
        } else {
            injVar = new inj(this, la3Var);
        }
        inj injVar2 = injVar;
        Object objM = injVar2.x;
        int i2 = injVar2.z;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM);
            utg utgVar = this.b.b;
            injVar2.v = str;
            injVar2.w = j;
            injVar2.z = 1;
            objM = utgVar.m(str, injVar2);
            if (objM != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            j = injVar2.w;
            str = injVar2.v;
            d26.N(objM);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objM);
                    return objM;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = injVar2.w;
            str2 = injVar2.v;
            d26.N(objM);
        }
        if (((zxj) objM).b()) {
            injVar2.v = null;
            injVar2.w = j2;
            injVar2.z = 3;
            objD = this.h.d(str2, injVar2);
            if (objD != jc3Var) {
                return jc3Var;
            }
            return objD;
        }
        return null;
        long j3 = j;
        String str3 = str;
        if (((Collection) objM).isEmpty()) {
            injVar2.v = str3;
            injVar2.w = j3;
            injVar2.z = 2;
            objM = this.c.r(str3, j3, false, injVar2);
            if (objM != jc3Var) {
                str2 = str3;
                j2 = j3;
                if (((zxj) objM).b()) {
                    injVar2.v = null;
                    injVar2.w = j2;
                    injVar2.z = 3;
                    objD = this.h.d(str2, injVar2);
                    if (objD != jc3Var) {
                        return objD;
                    }
                }
            }
            return jc3Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e2, code lost:
    
        if (r15 == r7) goto L42;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e2 -> B:43:0x00e5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.util.List r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.j(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0107  */
    /* JADX WARN: Code duplicated, block: B:39:0x010f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0124 A[PHI: r0 r13 r14
      0x0124: PHI (r0v15 vtg) = (r0v14 vtg), (r0v17 vtg) binds: [B:40:0x0122, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r13v11 d7d) = (r13v3 d7d), (r13v16 d7d) binds: [B:40:0x0122, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r14v18 java.lang.Object) = (r14v16 java.lang.Object), (r14v1 java.lang.Object) binds: [B:40:0x0122, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x012c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0147  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:62:0x0191 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x019d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r14.v(r0, r9, "Missing payload") != r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c7, code lost:
    
        if (r0.v(r2, r9, r14) == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fe, code lost:
    
        if (r0.v(r2, r9, r14) == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013d, code lost:
    
        if (r12.d(r13, r9) != r11) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.vtg r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.k(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d3 A[PHI: r11 r12 r14
      0x00d3: PHI (r11v4 vtg) = (r11v0 vtg), (r11v0 vtg), (r11v6 vtg) binds: [B:40:0x00c3, B:42:0x00d1, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r12v2 long) = (r12v0 long), (r12v0 long), (r12v5 long) binds: [B:40:0x00c3, B:42:0x00d1, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r14v3 uij) = (r14v0 uij), (r14v0 uij), (r14v4 uij) binds: [B:40:0x00c3, B:42:0x00d1, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r10.d(r14, r0) != r9) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        if (r10.f(r12, r0) != r9) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.vtg r11, long r12, defpackage.uij r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.l(vtg, long, uij, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r8.d(r9, r0) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (r8.h(r0, "error_waiting_for_list_creation", r9) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
    
        if (r8.d(r9, r0) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.la3 r9, defpackage.vtg r10, java.lang.String r11, boolean r12) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.mnj
            if (r0 == 0) goto L13
            r0 = r9
            mnj r0 = (defpackage.mnj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            mnj r0 = new mnj
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            mrj r8 = r8.b
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L49
            if (r1 == r5) goto L43
            if (r1 == r4) goto L3b
            if (r1 == r3) goto L35
            if (r1 == r2) goto L35
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r6
        L35:
            boolean r8 = r0.w
            defpackage.d26.N(r9)
            goto L9e
        L3b:
            boolean r12 = r0.w
            vtg r10 = r0.v
            defpackage.d26.N(r9)
            goto L6f
        L43:
            boolean r12 = r0.w
            defpackage.d26.N(r9)
            goto L9f
        L49:
            defpackage.d26.N(r9)
            if (r12 == 0) goto L61
            utg r8 = r8.b
            long r9 = r10.g()
            r0.v = r6
            r0.w = r12
            r0.z = r5
            java.lang.Object r8 = r8.d(r9, r0)
            if (r8 != r7) goto L9f
            goto L9c
        L61:
            utg r9 = r8.b
            r0.v = r10
            r0.w = r12
            r0.z = r4
            java.lang.Object r9 = r9.c(r11, r0)
            if (r9 == r7) goto L9c
        L6f:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 <= 0) goto L8a
            java.util.List r9 = defpackage.bn1.N(r10)
            r0.v = r6
            r0.w = r12
            r0.z = r3
            java.lang.String r10 = "error_waiting_for_list_creation"
            java.lang.Object r8 = r8.h(r0, r10, r9)
            if (r8 != r7) goto L9d
            goto L9c
        L8a:
            utg r8 = r8.b
            long r9 = r10.g()
            r0.v = r6
            r0.w = r12
            r0.z = r2
            java.lang.Object r8 = r8.d(r9, r0)
            if (r8 != r7) goto L9d
        L9c:
            return r7
        L9d:
            r8 = r12
        L9e:
            r12 = r8
        L9f:
            stj r8 = new stj
            r9 = 0
            r10 = 14
            r8.<init>(r12, r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.m(la3, vtg, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:60:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:0x0157  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014c, code lost:
    
        if (r1 == r11) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(java.util.List r17, boolean r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.n(java.util.List, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0173  */
    /* JADX WARN: Code duplicated, block: B:55:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0195  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object o(List list, anj anjVar, boolean z, la3 la3Var) {
        onj onjVar;
        o6k o6kVarD;
        Object objE;
        boolean z2;
        String str;
        anj anjVar2;
        List list2;
        Object objA;
        anj anjVar3;
        boolean z3;
        List list3;
        String str2;
        pcj pcjVar;
        pbd pbdVarA;
        uij uijVarC;
        anj anjVar4;
        List list4;
        onj onjVar2;
        Object objD;
        Object objC;
        Object objQ;
        Object objI;
        List list5;
        if (la3Var instanceof onj) {
            onjVar = (onj) la3Var;
            int i = onjVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                onjVar.C = i - Integer.MIN_VALUE;
            } else {
                onjVar = new onj(this, la3Var);
            }
        } else {
            onjVar = new onj(this, la3Var);
        }
        onj onjVar3 = onjVar;
        Object obj = onjVar3.A;
        int i2 = onjVar3.C;
        mrj mrjVar = this.b;
        Object obj2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj);
                String str3 = z ? "ADD_LIST_ITEM" : "REMOVE_LIST_ITEM";
                o6kVarD = wnj.d(list);
                String str4 = z ? "list.add" : "list.remove";
                String strC = mrjVar.a.c(o6k.Companion.serializer(), o6kVarD);
                onjVar3.v = list;
                onjVar3.w = anjVar;
                onjVar3.x = str3;
                onjVar3.y = o6kVarD;
                onjVar3.z = z;
                onjVar3.C = 1;
                objE = mrjVar.e(onjVar3, str4, strC, list);
                if (objE != obj2) {
                    z2 = z;
                    str = str3;
                    anjVar2 = anjVar;
                    list2 = list;
                    e7i e7iVar = new e7i(z2, this, anjVar2, o6kVarD, (String) objE, null);
                    onjVar3.v = list2;
                    onjVar3.w = anjVar2;
                    onjVar3.x = str;
                    onjVar3.y = null;
                    onjVar3.z = z2;
                    onjVar3.C = 2;
                    objA = mrjVar.a(e7iVar, onjVar3);
                    if (objA != obj2) {
                        anj anjVar5 = anjVar2;
                        obj = objA;
                        anjVar3 = anjVar5;
                        z3 = z2;
                        list3 = list2;
                        str2 = str;
                        pcjVar = (pcj) obj;
                        if (pcjVar instanceof ocj) {
                            onjVar3.v = null;
                            onjVar3.w = null;
                            onjVar3.x = null;
                            onjVar3.y = null;
                            onjVar3.z = z3;
                            onjVar3.C = 3;
                            objI = mrjVar.i(list3, (ocj) pcjVar, str2, onjVar3);
                            if (objI != obj2) {
                                return objI;
                            }
                        } else {
                            pcjVar.getClass();
                            pbdVarA = ((ncj) pcjVar).a();
                            mrjVar.getClass();
                            uijVarC = mrj.c(pbdVarA);
                            if (uijVarC == null) {
                                z6k z6kVar = (z6k) pbdVarA.d;
                                onjVar3.v = null;
                                onjVar3.w = null;
                                onjVar3.x = null;
                                onjVar3.y = null;
                                onjVar3.z = z3;
                                onjVar3.C = 4;
                                objQ = q(list3, z6kVar, anjVar3, z3, onjVar3);
                                if (objQ != obj2) {
                                    return objQ;
                                }
                            } else {
                                anjVar4 = anjVar3;
                                list4 = list3;
                                onjVar2 = onjVar3;
                                if (!(uijVarC instanceof pij) && z3) {
                                    leg.X0(this.i.a, null, lra.n(((pij) uijVarC).b(), list4.size(), str2, ": item quota reached (", "), dropping "), false);
                                    onjVar2.v = list4;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 5;
                                    if (mrjVar.b(list4, onjVar2) != obj2) {
                                        onjVar2.v = list4;
                                        onjVar2.w = null;
                                        onjVar2.x = null;
                                        onjVar2.y = null;
                                        onjVar2.z = z3;
                                        onjVar2.C = 6;
                                        if (this.f.a(onjVar2) != obj2) {
                                            list5 = list4;
                                            this.e.a.l("error_list_full_backend");
                                            return new stj(0, list5.size(), 13);
                                        }
                                    }
                                } else if (uijVarC.b() != 404 && uijVarC.a() == null) {
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 7;
                                    Object objE2 = e(list4, anjVar4, z3, onjVar2);
                                    if (objE2 != obj2) {
                                        return objE2;
                                    }
                                } else if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                    long jA = anjVar4.a();
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 8;
                                    objC = c(list4, jA, str2, onjVar2);
                                    if (objC != obj2) {
                                        return objC;
                                    }
                                } else {
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 9;
                                    objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                    if (objD != obj2) {
                                        return objD;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                z2 = onjVar3.z;
                o6k o6kVar = onjVar3.y;
                String str5 = onjVar3.x;
                anj anjVar6 = onjVar3.w;
                List list6 = onjVar3.v;
                d26.N(obj);
                objE = obj;
                anjVar2 = anjVar6;
                str = str5;
                list2 = list6;
                o6kVarD = o6kVar;
                e7i e7iVar2 = new e7i(z2, this, anjVar2, o6kVarD, (String) objE, null);
                onjVar3.v = list2;
                onjVar3.w = anjVar2;
                onjVar3.x = str;
                onjVar3.y = null;
                onjVar3.z = z2;
                onjVar3.C = 2;
                objA = mrjVar.a(e7iVar2, onjVar3);
                if (objA != obj2) {
                    anj anjVar7 = anjVar2;
                    obj = objA;
                    anjVar3 = anjVar7;
                    z3 = z2;
                    list3 = list2;
                    str2 = str;
                    pcjVar = (pcj) obj;
                    if (pcjVar instanceof ocj) {
                        onjVar3.v = null;
                        onjVar3.w = null;
                        onjVar3.x = null;
                        onjVar3.y = null;
                        onjVar3.z = z3;
                        onjVar3.C = 3;
                        objI = mrjVar.i(list3, (ocj) pcjVar, str2, onjVar3);
                        if (objI != obj2) {
                            return objI;
                        }
                    } else {
                        pcjVar.getClass();
                        pbdVarA = ((ncj) pcjVar).a();
                        mrjVar.getClass();
                        uijVarC = mrj.c(pbdVarA);
                        if (uijVarC == null) {
                            z6k z6kVar2 = (z6k) pbdVarA.d;
                            onjVar3.v = null;
                            onjVar3.w = null;
                            onjVar3.x = null;
                            onjVar3.y = null;
                            onjVar3.z = z3;
                            onjVar3.C = 4;
                            objQ = q(list3, z6kVar2, anjVar3, z3, onjVar3);
                            if (objQ != obj2) {
                                return objQ;
                            }
                        } else {
                            anjVar4 = anjVar3;
                            list4 = list3;
                            onjVar2 = onjVar3;
                            if (!(uijVarC instanceof pij)) {
                                if (uijVarC.b() != 404) {
                                    if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                        long jA2 = anjVar4.a();
                                        onjVar2.v = null;
                                        onjVar2.w = null;
                                        onjVar2.x = null;
                                        onjVar2.y = null;
                                        onjVar2.z = z3;
                                        onjVar2.C = 8;
                                        objC = c(list4, jA2, str2, onjVar2);
                                        if (objC != obj2) {
                                            return objC;
                                        }
                                    } else {
                                        onjVar2.v = null;
                                        onjVar2.w = null;
                                        onjVar2.x = null;
                                        onjVar2.y = null;
                                        onjVar2.z = z3;
                                        onjVar2.C = 9;
                                        objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                        if (objD != obj2) {
                                            return objD;
                                        }
                                    }
                                } else if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                    long jA3 = anjVar4.a();
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 8;
                                    objC = c(list4, jA3, str2, onjVar2);
                                    if (objC != obj2) {
                                        return objC;
                                    }
                                } else {
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 9;
                                    objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                    if (objD != obj2) {
                                        return objD;
                                    }
                                }
                            } else if (uijVarC.b() != 404) {
                                if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                    long jA4 = anjVar4.a();
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 8;
                                    objC = c(list4, jA4, str2, onjVar2);
                                    if (objC != obj2) {
                                        return objC;
                                    }
                                } else {
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 9;
                                    objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                    if (objD != obj2) {
                                        return objD;
                                    }
                                }
                            } else if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                long jA5 = anjVar4.a();
                                onjVar2.v = null;
                                onjVar2.w = null;
                                onjVar2.x = null;
                                onjVar2.y = null;
                                onjVar2.z = z3;
                                onjVar2.C = 8;
                                objC = c(list4, jA5, str2, onjVar2);
                                if (objC != obj2) {
                                    return objC;
                                }
                            } else {
                                onjVar2.v = null;
                                onjVar2.w = null;
                                onjVar2.x = null;
                                onjVar2.y = null;
                                onjVar2.z = z3;
                                onjVar2.C = 9;
                                objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                if (objD != obj2) {
                                    return objD;
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 2:
                boolean z4 = onjVar3.z;
                str2 = onjVar3.x;
                anj anjVar8 = onjVar3.w;
                List list7 = onjVar3.v;
                d26.N(obj);
                anjVar3 = anjVar8;
                z3 = z4;
                list3 = list7;
                pcjVar = (pcj) obj;
                if (pcjVar instanceof ocj) {
                    onjVar3.v = null;
                    onjVar3.w = null;
                    onjVar3.x = null;
                    onjVar3.y = null;
                    onjVar3.z = z3;
                    onjVar3.C = 3;
                    objI = mrjVar.i(list3, (ocj) pcjVar, str2, onjVar3);
                    if (objI != obj2) {
                        return objI;
                    }
                } else {
                    pcjVar.getClass();
                    pbdVarA = ((ncj) pcjVar).a();
                    mrjVar.getClass();
                    uijVarC = mrj.c(pbdVarA);
                    if (uijVarC == null) {
                        z6k z6kVar3 = (z6k) pbdVarA.d;
                        onjVar3.v = null;
                        onjVar3.w = null;
                        onjVar3.x = null;
                        onjVar3.y = null;
                        onjVar3.z = z3;
                        onjVar3.C = 4;
                        objQ = q(list3, z6kVar3, anjVar3, z3, onjVar3);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    } else {
                        anjVar4 = anjVar3;
                        list4 = list3;
                        onjVar2 = onjVar3;
                        if (!(uijVarC instanceof pij)) {
                            if (uijVarC.b() != 404) {
                                if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                    long jA6 = anjVar4.a();
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 8;
                                    objC = c(list4, jA6, str2, onjVar2);
                                    if (objC != obj2) {
                                        return objC;
                                    }
                                } else {
                                    onjVar2.v = null;
                                    onjVar2.w = null;
                                    onjVar2.x = null;
                                    onjVar2.y = null;
                                    onjVar2.z = z3;
                                    onjVar2.C = 9;
                                    objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                    if (objD != obj2) {
                                        return objD;
                                    }
                                }
                            } else if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                long jA7 = anjVar4.a();
                                onjVar2.v = null;
                                onjVar2.w = null;
                                onjVar2.x = null;
                                onjVar2.y = null;
                                onjVar2.z = z3;
                                onjVar2.C = 8;
                                objC = c(list4, jA7, str2, onjVar2);
                                if (objC != obj2) {
                                    return objC;
                                }
                            } else {
                                onjVar2.v = null;
                                onjVar2.w = null;
                                onjVar2.x = null;
                                onjVar2.y = null;
                                onjVar2.z = z3;
                                onjVar2.C = 9;
                                objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                if (objD != obj2) {
                                    return objD;
                                }
                            }
                        } else if (uijVarC.b() != 404) {
                            if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                                long jA8 = anjVar4.a();
                                onjVar2.v = null;
                                onjVar2.w = null;
                                onjVar2.x = null;
                                onjVar2.y = null;
                                onjVar2.z = z3;
                                onjVar2.C = 8;
                                objC = c(list4, jA8, str2, onjVar2);
                                if (objC != obj2) {
                                    return objC;
                                }
                            } else {
                                onjVar2.v = null;
                                onjVar2.w = null;
                                onjVar2.x = null;
                                onjVar2.y = null;
                                onjVar2.z = z3;
                                onjVar2.C = 9;
                                objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                                if (objD != obj2) {
                                    return objD;
                                }
                            }
                        } else if (e77.i(uijVarC.a(), "DYNAMIC_LIST_READONLY")) {
                            long jA9 = anjVar4.a();
                            onjVar2.v = null;
                            onjVar2.w = null;
                            onjVar2.x = null;
                            onjVar2.y = null;
                            onjVar2.z = z3;
                            onjVar2.C = 8;
                            objC = c(list4, jA9, str2, onjVar2);
                            if (objC != obj2) {
                                return objC;
                            }
                        } else {
                            onjVar2.v = null;
                            onjVar2.w = null;
                            onjVar2.x = null;
                            onjVar2.y = null;
                            onjVar2.z = z3;
                            onjVar2.C = 9;
                            objD = mrjVar.d(list4, uijVarC, str2, onjVar2);
                            if (objD != obj2) {
                                return objD;
                            }
                        }
                    }
                }
                return obj2;
            case 3:
            case 4:
            case 7:
            case 8:
            case 9:
                d26.N(obj);
                return obj;
            case 5:
                boolean z5 = onjVar3.z;
                List list8 = onjVar3.v;
                d26.N(obj);
                z3 = z5;
                list4 = list8;
                onjVar2 = onjVar3;
                onjVar2.v = list4;
                onjVar2.w = null;
                onjVar2.x = null;
                onjVar2.y = null;
                onjVar2.z = z3;
                onjVar2.C = 6;
                if (this.f.a(onjVar2) != obj2) {
                    list5 = list4;
                    this.e.a.l("error_list_full_backend");
                    return new stj(0, list5.size(), 13);
                }
                return obj2;
            case 6:
                list5 = onjVar3.v;
                d26.N(obj);
                this.e.a.l("error_list_full_backend");
                return new stj(0, list5.size(), 13);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:31:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0117  */
    /* JADX WARN: Code duplicated, block: B:34:0x0129  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Iterator, tyj, vtg] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f0 -> B:27:0x00f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(defpackage.vtg r20, long r21, java.util.List r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnj.p(vtg, long, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0132  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0151  */
    /* JADX WARN: Code duplicated, block: B:60:0x0153 A[PHI: r1 r2 r4 r8 r9
      0x0153: PHI (r1v15 boolean) = (r1v14 boolean), (r1v18 boolean) binds: [B:55:0x0139, B:59:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r2v15 java.util.List) = (r2v14 java.util.List), (r2v17 java.util.List) binds: [B:55:0x0139, B:59:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r4v13 java.util.List) = (r4v12 java.util.List), (r4v15 java.util.List) binds: [B:55:0x0139, B:59:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r8v3 java.util.List) = (r8v2 java.util.List), (r8v4 java.util.List) binds: [B:55:0x0139, B:59:0x0152] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r9v5 anj) = (r9v4 anj), (r9v6 anj) binds: [B:55:0x0139, B:59:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:68:0x0180  */
    /* JADX WARN: Code duplicated, block: B:71:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object q(List list, z6k z6kVar, anj anjVar, boolean z, la3 la3Var) {
        qnj qnjVar;
        List listG;
        List listG2;
        List listE1;
        anj anjVar2;
        boolean z2;
        List list2;
        s6k s6kVar;
        ArrayList arrayListF1;
        List list3;
        anj anjVar3;
        boolean z3;
        long jA;
        List list4;
        String strB;
        boolean z4;
        List list5;
        List list6;
        List list7;
        if (la3Var instanceof qnj) {
            qnjVar = (qnj) la3Var;
            int i = qnjVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                qnjVar.C = i - Integer.MIN_VALUE;
            } else {
                qnjVar = new qnj(this, la3Var);
            }
        } else {
            qnjVar = new qnj(this, la3Var);
        }
        Object obj = qnjVar.A;
        int i2 = qnjVar.C;
        mrj mrjVar = this.b;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            Set set = wnj.a;
            List listC = z6kVar != null ? z6kVar.c() : null;
            List list8 = mp4.q;
            if (listC == null) {
                listC = list8;
            }
            listG = wnj.g(list, listC);
            List listE2 = ql2.e1(list, ql2.D1(listG));
            List listB = z6kVar != null ? z6kVar.b() : null;
            if (listB != null) {
                list8 = listB;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list8) {
                if (!wnj.b((s6k) obj3)) {
                    arrayList.add(obj3);
                }
            }
            listG2 = wnj.g(listE2, arrayList);
            listE1 = ql2.e1(ql2.e1(list, ql2.D1(listG)), ql2.D1(listG2));
            if (listG2.isEmpty()) {
                anjVar2 = anjVar;
                z2 = z;
                arrayListF1 = ql2.f1(listE1, listG);
                qnjVar.v = anjVar2;
                qnjVar.w = listG;
                qnjVar.x = listG2;
                qnjVar.y = listE1;
                qnjVar.z = z2;
                qnjVar.C = 2;
                if (mrjVar.b(arrayListF1, qnjVar) != obj2) {
                    list3 = listG;
                    anjVar3 = anjVar2;
                    z3 = z2;
                    if (listE1.isEmpty()) {
                        if (list3.isEmpty()) {
                            return new stj(listE1.size(), listG2.size(), 12);
                        }
                        if (z3) {
                            strB = anjVar3.b();
                            qnjVar.v = null;
                            qnjVar.w = list3;
                            qnjVar.x = listG2;
                            qnjVar.y = listE1;
                            qnjVar.z = z3;
                            qnjVar.C = 4;
                            if (f(qnjVar, strB, list3) != obj2) {
                                z4 = z3;
                                list5 = listE1;
                                list6 = list3;
                                list7 = listG2;
                                list3 = list6;
                                listG2 = list7;
                                listE1 = list5;
                                z3 = z4;
                            }
                        }
                        if (z3) {
                        }
                    }
                    jA = anjVar3.a();
                    qnjVar.v = anjVar3;
                    qnjVar.w = list3;
                    qnjVar.x = listG2;
                    qnjVar.y = listE1;
                    qnjVar.z = z3;
                    qnjVar.C = 3;
                    if (mrjVar.f(jA, qnjVar) != obj2) {
                        list4 = listG2;
                        listG2 = list4;
                        if (list3.isEmpty()) {
                            return new stj(listE1.size(), listG2.size(), 12);
                        }
                        if (z3) {
                            strB = anjVar3.b();
                            qnjVar.v = null;
                            qnjVar.w = list3;
                            qnjVar.x = listG2;
                            qnjVar.y = listE1;
                            qnjVar.z = z3;
                            qnjVar.C = 4;
                            if (f(qnjVar, strB, list3) != obj2) {
                                z4 = z3;
                                list5 = listE1;
                                list6 = list3;
                                list7 = listG2;
                                list3 = list6;
                                listG2 = list7;
                                listE1 = list5;
                                z3 = z4;
                            }
                        }
                        if (z3) {
                        }
                    }
                }
            } else {
                String strP = bjb.p("refused: ", (z6kVar == null || (s6kVar = (s6k) ql2.M0(z6kVar.b())) == null) ? null : s6kVar.a());
                anjVar2 = anjVar;
                qnjVar.v = anjVar2;
                qnjVar.w = listG;
                qnjVar.x = listG2;
                qnjVar.y = listE1;
                z2 = z;
                qnjVar.z = z2;
                qnjVar.C = 1;
                if (mrjVar.g(qnjVar, strP, listG2) != obj2) {
                    list2 = listG2;
                }
            }
            return obj2;
        }
        if (i2 == 1) {
            boolean z5 = qnjVar.z;
            listE1 = qnjVar.y;
            list2 = qnjVar.x;
            listG = qnjVar.w;
            anjVar2 = qnjVar.v;
            d26.N(obj);
            z2 = z5;
        } else {
            if (i2 == 2) {
                z3 = qnjVar.z;
                listE1 = qnjVar.y;
                List list9 = qnjVar.x;
                List list10 = qnjVar.w;
                anj anjVar4 = qnjVar.v;
                d26.N(obj);
                listG2 = list9;
                list3 = list10;
                anjVar3 = anjVar4;
                if (listE1.isEmpty()) {
                    if (list3.isEmpty()) {
                        return new stj(listE1.size(), listG2.size(), 12);
                    }
                    if (z3) {
                        strB = anjVar3.b();
                        qnjVar.v = null;
                        qnjVar.w = list3;
                        qnjVar.x = listG2;
                        qnjVar.y = listE1;
                        qnjVar.z = z3;
                        qnjVar.C = 4;
                        if (f(qnjVar, strB, list3) != obj2) {
                            z4 = z3;
                            list5 = listE1;
                            list6 = list3;
                            list7 = listG2;
                        }
                    }
                    if (z3) {
                    }
                }
                jA = anjVar3.a();
                qnjVar.v = anjVar3;
                qnjVar.w = list3;
                qnjVar.x = listG2;
                qnjVar.y = listE1;
                qnjVar.z = z3;
                qnjVar.C = 3;
                if (mrjVar.f(jA, qnjVar) != obj2) {
                    list4 = listG2;
                    listG2 = list4;
                    if (list3.isEmpty()) {
                        return new stj(listE1.size(), listG2.size(), 12);
                    }
                    if (z3) {
                        strB = anjVar3.b();
                        qnjVar.v = null;
                        qnjVar.w = list3;
                        qnjVar.x = listG2;
                        qnjVar.y = listE1;
                        qnjVar.z = z3;
                        qnjVar.C = 4;
                        if (f(qnjVar, strB, list3) != obj2) {
                            z4 = z3;
                            list5 = listE1;
                            list6 = list3;
                            list7 = listG2;
                        }
                    }
                    if (z3) {
                    }
                }
                return obj2;
            }
            if (i2 == 3) {
                z3 = qnjVar.z;
                listE1 = qnjVar.y;
                list4 = qnjVar.x;
                list3 = qnjVar.w;
                anjVar3 = qnjVar.v;
                d26.N(obj);
                listG2 = list4;
                if (list3.isEmpty()) {
                    return new stj(listE1.size(), listG2.size(), 12);
                }
                if (z3) {
                    strB = anjVar3.b();
                    qnjVar.v = null;
                    qnjVar.w = list3;
                    qnjVar.x = listG2;
                    qnjVar.y = listE1;
                    qnjVar.z = z3;
                    qnjVar.C = 4;
                    if (f(qnjVar, strB, list3) != obj2) {
                        z4 = z3;
                        list5 = listE1;
                        list6 = list3;
                        list7 = listG2;
                    }
                    return obj2;
                }
                return z3 ? new stj(listE1.size(), list3.size() + listG2.size(), 12) : new stj(list3.size() + listE1.size(), listG2.size(), 12);
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = qnjVar.z;
            list5 = qnjVar.y;
            list7 = qnjVar.x;
            list6 = qnjVar.w;
            d26.N(obj);
        }
        list3 = list6;
        listG2 = list7;
        listE1 = list5;
        z3 = z4;
        if (z3) {
        }
        listG2 = list2;
        arrayListF1 = ql2.f1(listE1, listG);
        qnjVar.v = anjVar2;
        qnjVar.w = listG;
        qnjVar.x = listG2;
        qnjVar.y = listE1;
        qnjVar.z = z2;
        qnjVar.C = 2;
        if (mrjVar.b(arrayListF1, qnjVar) != obj2) {
            list3 = listG;
            anjVar3 = anjVar2;
            z3 = z2;
            if (listE1.isEmpty()) {
                if (list3.isEmpty()) {
                    return new stj(listE1.size(), listG2.size(), 12);
                }
                if (z3) {
                    strB = anjVar3.b();
                    qnjVar.v = null;
                    qnjVar.w = list3;
                    qnjVar.x = listG2;
                    qnjVar.y = listE1;
                    qnjVar.z = z3;
                    qnjVar.C = 4;
                    if (f(qnjVar, strB, list3) != obj2) {
                        z4 = z3;
                        list5 = listE1;
                        list6 = list3;
                        list7 = listG2;
                        list3 = list6;
                        listG2 = list7;
                        listE1 = list5;
                        z3 = z4;
                    }
                }
                if (z3) {
                }
            }
            jA = anjVar3.a();
            qnjVar.v = anjVar3;
            qnjVar.w = list3;
            qnjVar.x = listG2;
            qnjVar.y = listE1;
            qnjVar.z = z3;
            qnjVar.C = 3;
            if (mrjVar.f(jA, qnjVar) != obj2) {
                list4 = listG2;
                listG2 = list4;
                if (list3.isEmpty()) {
                    return new stj(listE1.size(), listG2.size(), 12);
                }
                if (z3) {
                    strB = anjVar3.b();
                    qnjVar.v = null;
                    qnjVar.w = list3;
                    qnjVar.x = listG2;
                    qnjVar.y = listE1;
                    qnjVar.z = z3;
                    qnjVar.C = 4;
                    if (f(qnjVar, strB, list3) != obj2) {
                        z4 = z3;
                        list5 = listE1;
                        list6 = list3;
                        list7 = listG2;
                        list3 = list6;
                        listG2 = list7;
                        listE1 = list5;
                        z3 = z4;
                    }
                }
                if (z3) {
                }
            }
        }
        return obj2;
    }
}
