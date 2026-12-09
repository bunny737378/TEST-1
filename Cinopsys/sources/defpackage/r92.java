package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class r92 implements l3d {
    public final /* synthetic */ byte a;
    public final g4d b;
    public final hc3 c;
    public final tv5 d;

    public r92(g4d g4dVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                ufg ufgVarQ = jn4.q();
                ay3 ay3Var = xc4.a;
                da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
                this.b = g4dVar;
                this.c = da3VarA;
                this.d = new tv5();
                break;
            default:
                ufg ufgVarQ2 = jn4.q();
                ay3 ay3Var2 = xc4.a;
                da3 da3VarA2 = bv3.a(i53.G(ufgVarQ2, gx3.u));
                this.b = g4dVar;
                this.c = da3VarA2;
                this.d = new tv5();
                break;
        }
    }

    public static teg d(j33 j33Var) {
        meg megVarR;
        if (j33Var == null) {
            return reg.a;
        }
        q4d q4dVar = (q4d) j33Var.get("default");
        return (q4dVar == null || (megVarR = s6e.R(q4dVar.c)) == null) ? seg.a : new qeg(megVarR);
    }

    @Override // defpackage.l3d
    public final void a(int i) {
        byte b = this.a;
        ja3 ja3Var = null;
        hc3 hc3Var = this.c;
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new fl0(this, i, ja3Var, (byte) 1), 3);
                break;
            default:
                i53.A(hc3Var, null, null, new fl0(this, i, ja3Var, (byte) 13), 3);
                break;
        }
    }

    @Override // defpackage.l3d
    public final void b(int i) {
        byte b = this.a;
        tv5 tv5Var = this.d;
        switch (b) {
            case 0:
                tv5Var.a(i);
                break;
            default:
                tv5Var.a(i);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        oeg oegVar;
        Object obj;
        if (la3Var instanceof oeg) {
            oegVar = (oeg) la3Var;
            int i = oegVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                oegVar.x = i - Integer.MIN_VALUE;
            } else {
                oegVar = new oeg(this, la3Var);
            }
        } else {
            oegVar = new oeg(this, la3Var);
        }
        Object objZ = oegVar.v;
        jc3 jc3Var = jc3.q;
        int i2 = oegVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objZ);
            tv5 tv5Var = this.d;
            int i3 = this.b.u.get();
            synchronized (tv5Var.a) {
                obj = tv5Var.b;
                if (tv5Var.c < i3) {
                    obj = null;
                }
            }
            teg tegVar = (teg) obj;
            if (tegVar != null) {
                return tegVar;
            }
            g4d g4dVar = this.b;
            neg negVar = new neg((byte) 0);
            epc epcVar = new epc(this, ja3Var, (byte) 11);
            oegVar.x = 1;
            objZ = n7b.Z(g4dVar, negVar, epcVar, oegVar);
            if (objZ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        teg tegVar2 = (teg) objZ;
        return tegVar2 == null ? seg.a : tegVar2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x01e5, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object e(int i, la3 la3Var) {
        q92 q92Var;
        int i2;
        Set set;
        ArrayList arrayList;
        Map mapB0;
        se8 se8Var;
        String str;
        i92 i92Var;
        k3b k3bVar;
        peg pegVar;
        teg tegVarD;
        se8 se8Var2;
        String string;
        r92 r92Var = this;
        int i3 = i;
        byte b = r92Var.a;
        jc3 jc3Var = jc3.q;
        g4d g4dVar = r92Var.b;
        woi woiVar = woi.a;
        tv5 tv5Var = r92Var.d;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                if (la3Var instanceof q92) {
                    q92Var = (q92) la3Var;
                    int i4 = q92Var.z;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        q92Var.z = i4 - Integer.MIN_VALUE;
                    } else {
                        q92Var = new q92(r92Var, la3Var);
                    }
                } else {
                    q92Var = new q92(r92Var, la3Var);
                }
                Object objE = q92Var.x;
                int i5 = q92Var.z;
                if (i5 == 0) {
                    d26.N(objE);
                    if (!tv5Var.b(i3)) {
                        l4d l4dVar = l4d.CheckpointRules;
                        q92Var.v = i3;
                        q92Var.z = 1;
                        objE = g4dVar.e(l4dVar, q92Var);
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (i5 == 1) {
                    i3 = q92Var.v;
                    d26.N(objE);
                } else {
                    if (i5 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = q92Var.v;
                    set = q92Var.w;
                    d26.N(objE);
                }
                arrayList = new ArrayList();
                for (k3b k3bVar2 : (Iterable) objE) {
                    str = (String) k3bVar2.q;
                    i92Var = (i92) k3bVar2.t;
                    if (i92Var != null) {
                        k3bVar = new k3b(str, i92Var);
                    } else {
                        k3bVar = null;
                    }
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                mapB0 = jk8.b0(arrayList);
                se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Warmed checkpoint rules cache: " + mapB0.size() + " of " + set.size() + " prefetch checkpoint(s).");
                }
                tv5Var.c(i2, mapB0);
                return woiVar;
                j33 j33Var = (j33) objE;
                if (j33Var != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : j33Var.q.entrySet()) {
                        if (((q4d) entry.getValue()).b) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap.keySet();
                    oy0 oy0Var = new oy0((byte) 3, ja3Var, (Object) setKeySet, (Object) r92Var);
                    q92Var.w = setKeySet;
                    q92Var.v = i3;
                    q92Var.z = 2;
                    Object objQ = bv3.q(q92Var, oy0Var);
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                    objE = objQ;
                    i2 = i3;
                    set = setKeySet;
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        str = (String) k3bVar2.q;
                        i92Var = (i92) k3bVar2.t;
                        if (i92Var != null) {
                            k3bVar = new k3b(str, i92Var);
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            arrayList.add(k3bVar);
                        }
                    }
                    mapB0 = jk8.b0(arrayList);
                    se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Warmed checkpoint rules cache: " + mapB0.size() + " of " + set.size() + " prefetch checkpoint(s).");
                    }
                    tv5Var.c(i2, mapB0);
                }
                return woiVar;
            default:
                if (la3Var instanceof peg) {
                    pegVar = (peg) la3Var;
                    int i6 = pegVar.z;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        pegVar.z = i6 - Integer.MIN_VALUE;
                    } else {
                        pegVar = new peg(r92Var, la3Var);
                    }
                } else {
                    pegVar = new peg(r92Var, la3Var);
                }
                Object objT = pegVar.x;
                int i7 = pegVar.z;
                if (i7 == 0) {
                    d26.N(objT);
                    if (!tv5Var.b(i3)) {
                        pegVar.v = i3;
                        pegVar.z = 1;
                        objT = i53.T(g4dVar.f, new vb2(g4dVar, ja3Var, (byte) 6), pegVar);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (i7 == 1) {
                    i3 = pegVar.v;
                    d26.N(objT);
                } else {
                    if (i7 == 2) {
                        int i8 = pegVar.v;
                        r92 r92Var2 = pegVar.w;
                        d26.N(objT);
                        i3 = i8;
                        r92Var = r92Var2;
                        r92Var.getClass();
                        tegVarD = d((j33) objT);
                        if (g4dVar.u.get() == i3 && tv5Var.c(i3, tegVarD)) {
                            se8Var2 = se8.VERBOSE;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                String strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                                if (tegVarD instanceof qeg) {
                                    StringBuilder sb = new StringBuilder("Warmed subscriber dimensions cache: ");
                                    qeg qegVar = (qeg) tegVarD;
                                    sb.append(qegVar.a().b().size());
                                    sb.append(" dimension(s) as of ");
                                    sb.append(qegVar.a().a());
                                    sb.append('.');
                                    string = sb.toString();
                                } else if (tegVarD.equals(reg.a)) {
                                    string = "Warmed subscriber dimensions cache: the topic is not configured.";
                                } else if (!tegVarD.equals(seg.a)) {
                                    string = "Warmed subscriber dimensions cache: the topic carries no usable default item.";
                                } else {
                                    qp3.c();
                                }
                                Log.v(strL, string);
                            }
                        }
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
                if (((Boolean) objT).booleanValue()) {
                    l4d l4dVar2 = l4d.SubscriberDimensions;
                    pegVar.w = r92Var;
                    pegVar.v = i3;
                    pegVar.z = 2;
                    objT = g4dVar.e(l4dVar2, pegVar);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    r92Var.getClass();
                    tegVarD = d((j33) objT);
                    if (g4dVar.u.get() == i3) {
                        se8Var2 = se8.VERBOSE;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL2 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            if (tegVarD instanceof qeg) {
                                StringBuilder sb2 = new StringBuilder("Warmed subscriber dimensions cache: ");
                                qeg qegVar2 = (qeg) tegVarD;
                                sb2.append(qegVar2.a().b().size());
                                sb2.append(" dimension(s) as of ");
                                sb2.append(qegVar2.a().a());
                                sb2.append('.');
                                string = sb2.toString();
                            } else if (tegVarD.equals(reg.a)) {
                                string = "Warmed subscriber dimensions cache: the topic is not configured.";
                            } else {
                                if (!tegVarD.equals(seg.a)) {
                                    qp3.c();
                                    return null;
                                }
                                string = "Warmed subscriber dimensions cache: the topic carries no usable default item.";
                            }
                            Log.v(strL2, string);
                        }
                    }
                }
                return woiVar;
        }
    }

    public final void f(int i) {
        byte b = this.a;
        ja3 ja3Var = null;
        hc3 hc3Var = this.c;
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new hl0(this, i, ja3Var, (byte) 2), 3);
                break;
            default:
                i53.A(hc3Var, null, null, new hl0(this, i, ja3Var, (byte) 4), 3);
                break;
        }
    }
}
