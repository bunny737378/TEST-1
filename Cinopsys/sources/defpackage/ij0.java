package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ij0 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ij0(String str, int i, ob8 ob8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.z = str;
        this.x = i;
        this.A = ob8Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db A[Catch: Exception -> 0x012d, PHI: r0 r1
      0x00db: PHI (r0v17 tui) = (r0v16 tui), (r0v23 tui) binds: [B:40:0x00d9, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r1v14 afi) = (r1v13 afi), (r1v26 afi) binds: [B:40:0x00d9, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x012d, blocks: (B:9:0x001e, B:51:0x0100, B:14:0x0031, B:41:0x00db, B:48:0x00f3, B:44:0x00ea, B:17:0x003e, B:30:0x009d, B:32:0x00a5, B:34:0x00a9, B:37:0x00b7, B:18:0x0042, B:23:0x0067, B:25:0x006f, B:53:0x0106, B:55:0x010a, B:58:0x0112, B:57:0x0110, B:21:0x004b), top: B:66:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:9:0x001e, B:51:0x0100, B:14:0x0031, B:41:0x00db, B:48:0x00f3, B:44:0x00ea, B:17:0x003e, B:30:0x009d, B:32:0x00a5, B:34:0x00a9, B:37:0x00b7, B:18:0x0042, B:23:0x0067, B:25:0x006f, B:53:0x0106, B:55:0x010a, B:58:0x0112, B:57:0x0110, B:21:0x004b), top: B:66:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fd, code lost:
    
        if (r2.e(r1, r17) == r8) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object A(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij0.A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c3 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, PHI: r1 r4 r6
      0x0114: PHI (r1v12 java.util.List) = (r1v11 java.util.List), (r1v19 java.util.List) binds: [B:44:0x0112, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0114: PHI (r4v14 java.util.Set) = (r4v13 java.util.Set), (r4v20 java.util.Set) binds: [B:44:0x0112, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0114: PHI (r6v3 java.lang.Object) = (r6v2 java.lang.Object), (r6v9 java.lang.Object) binds: [B:44:0x0112, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0132 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0148 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0162  */
    /* JADX WARN: Code duplicated, block: B:57:0x0165 A[Catch: Exception -> 0x01a8, CancellationException -> 0x01be, TryCatch #2 {CancellationException -> 0x01be, Exception -> 0x01a8, blocks: (B:9:0x0028, B:65:0x0190, B:14:0x003d, B:45:0x0114, B:46:0x0127, B:48:0x0132, B:50:0x0148, B:54:0x0159, B:57:0x0165, B:60:0x0173, B:61:0x0177, B:17:0x004b, B:34:0x00b2, B:35:0x00bd, B:37:0x00c3, B:39:0x00e2, B:42:0x00f2, B:43:0x00f6, B:18:0x0051, B:23:0x006b, B:25:0x0071, B:27:0x008d, B:29:0x0091, B:31:0x009b, B:32:0x009d, B:67:0x01a2, B:68:0x01a7, B:21:0x005a), top: B:77:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00bd A[SYNTHETIC] */
    private final Object z(Object obj) {
        Object objD;
        List list;
        Object objM0;
        ArrayList arrayList;
        Set setD1;
        Object objM1;
        ol8 ol8VarO;
        String str;
        ArrayList arrayList2;
        Iterator it;
        ahd ahdVar;
        x6i x6iVar;
        List list2;
        int i;
        zbi zbiVar;
        String strValueOf;
        k3b k3bVar;
        long jA;
        Long lValueOf;
        f7i f7iVar = (f7i) this.A;
        ef8 ef8Var = f7iVar.u;
        byte b = this.x;
        int i2 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                x40 x40Var = new x40(f7iVar, ja3Var, (byte) 19);
                this.x = (byte) 1;
                objD = f7iVar.d(x40Var, 1, "smart lists", this);
                if (objD != jc3Var) {
                }
                return jc3Var;
            }
            if (b == 1) {
                d26.N(obj);
                objD = obj;
            } else {
                if (b == 2) {
                    list = (List) this.y;
                    d26.N(obj);
                    objM0 = obj;
                    arrayList = new ArrayList();
                    for (String str2 : (Iterable) objM0) {
                        Pattern patternCompile = Pattern.compile("\"localId\":\"([^\"]+)\"");
                        patternCompile.getClass();
                        str2.getClass();
                        Matcher matcher = patternCompile.matcher(str2);
                        matcher.getClass();
                        ol8VarO = s06.O(matcher, 0, str2);
                        if (ol8VarO != null) {
                            str = (String) ((ml8) ol8VarO.a()).get(1);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                    setD1 = ql2.D1(arrayList);
                    rvf rvfVar = f7iVar.o;
                    this.y = list;
                    this.z = setD1;
                    this.x = (byte) 3;
                    objM1 = leg.M0(this, new tse(i2, ja3Var, (byte) 8), rvfVar.a, true, false);
                    if (objM1 != jc3Var) {
                        mxf mxfVarV = bf3.V(list, (List) objM1, setD1);
                        nz6 nz6VarE1 = ql2.E1(list);
                        arrayList2 = new ArrayList();
                        it = nz6VarE1.iterator();
                        while (((oz6) it).u.hasNext()) {
                            mz6 mz6Var = (mz6) ((oz6) it).next();
                            i = mz6Var.a;
                            wbi wbiVar = (wbi) mz6Var.b;
                            wbiVar.getClass();
                            zbiVar = wbiVar.e;
                            if (zbiVar != null) {
                                jA = zbiVar.a();
                                lValueOf = Long.valueOf(jA);
                                if (jA <= 0) {
                                    lValueOf = null;
                                }
                                if (lValueOf != null) {
                                    strValueOf = String.valueOf(lValueOf.longValue());
                                } else {
                                    strValueOf = null;
                                }
                            } else {
                                strValueOf = null;
                            }
                            if (strValueOf != null) {
                                k3bVar = new k3b(strValueOf, new Integer(i));
                            } else {
                                k3bVar = null;
                            }
                            if (k3bVar != null) {
                                arrayList2.add(k3bVar);
                            }
                        }
                        Map mapB0 = jk8.b0(arrayList2);
                        ahdVar = f7iVar.a;
                        x6iVar = new x6i(mxfVarV, f7iVar, mapB0, null);
                        this.y = list;
                        this.z = null;
                        this.x = (byte) 4;
                        if (ahdVar.a(this, x6iVar) != jc3Var) {
                            list2 = list;
                        }
                    }
                    return jc3Var;
                }
                if (b == 3) {
                    Set set = (Set) this.z;
                    List list3 = (List) this.y;
                    d26.N(obj);
                    setD1 = set;
                    list = list3;
                    objM1 = obj;
                    mxf mxfVarV2 = bf3.V(list, (List) objM1, setD1);
                    nz6 nz6VarE2 = ql2.E1(list);
                    arrayList2 = new ArrayList();
                    it = nz6VarE2.iterator();
                    while (((oz6) it).u.hasNext()) {
                        mz6 mz6Var2 = (mz6) ((oz6) it).next();
                        i = mz6Var2.a;
                        wbi wbiVar2 = (wbi) mz6Var2.b;
                        wbiVar2.getClass();
                        zbiVar = wbiVar2.e;
                        if (zbiVar != null) {
                            jA = zbiVar.a();
                            lValueOf = Long.valueOf(jA);
                            if (jA <= 0) {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                strValueOf = String.valueOf(lValueOf.longValue());
                            } else {
                                strValueOf = null;
                            }
                        } else {
                            strValueOf = null;
                        }
                        if (strValueOf != null) {
                            k3bVar = new k3b(strValueOf, new Integer(i));
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            arrayList2.add(k3bVar);
                        }
                    }
                    Map mapB1 = jk8.b0(arrayList2);
                    ahdVar = f7iVar.a;
                    x6iVar = new x6i(mxfVarV2, f7iVar, mapB1, null);
                    this.y = list;
                    this.z = null;
                    this.x = (byte) 4;
                    if (ahdVar.a(this, x6iVar) != jc3Var) {
                        list2 = list;
                    }
                    return jc3Var;
                }
                if (b != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list2 = (List) this.y;
                d26.N(obj);
            }
            list2.size();
            return new m60(new Integer(list2.size()));
            u5i u5iVar = (u5i) objD;
            if (u5iVar instanceof s5i) {
                leg.X0(ef8Var.a, null, ((s5i) u5iVar).a().concat(" - aborting smart lists pull"), false);
                return new l60(((s5i) u5iVar).a());
            }
            if (!(u5iVar instanceof t5i)) {
                throw new wv2();
            }
            list = (List) ((t5i) u5iVar).a.d;
            if (list == null) {
                list = mp4.q;
            }
            utg utgVar = f7iVar.m;
            this.y = list;
            this.x = (byte) 2;
            objM0 = leg.M0(this, new tse(i2, ja3Var, (byte) 14), utgVar.a, true, false);
            if (objM0 != jc3Var) {
                arrayList = new ArrayList();
                while (r4.hasNext()) {
                    Pattern patternCompile2 = Pattern.compile("\"localId\":\"([^\"]+)\"");
                    patternCompile2.getClass();
                    str2.getClass();
                    Matcher matcher2 = patternCompile2.matcher(str2);
                    matcher2.getClass();
                    ol8VarO = s06.O(matcher2, 0, str2);
                    if (ol8VarO != null) {
                        str = (String) ((ml8) ol8VarO.a()).get(1);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                setD1 = ql2.D1(arrayList);
                rvf rvfVar2 = f7iVar.o;
                this.y = list;
                this.z = setD1;
                this.x = (byte) 3;
                objM1 = leg.M0(this, new tse(i2, ja3Var, (byte) 8), rvfVar2.a, true, false);
                if (objM1 != jc3Var) {
                    mxf mxfVarV3 = bf3.V(list, (List) objM1, setD1);
                    nz6 nz6VarE3 = ql2.E1(list);
                    arrayList2 = new ArrayList();
                    it = nz6VarE3.iterator();
                    while (((oz6) it).u.hasNext()) {
                        mz6 mz6Var3 = (mz6) ((oz6) it).next();
                        i = mz6Var3.a;
                        wbi wbiVar3 = (wbi) mz6Var3.b;
                        wbiVar3.getClass();
                        zbiVar = wbiVar3.e;
                        if (zbiVar != null) {
                            jA = zbiVar.a();
                            lValueOf = Long.valueOf(jA);
                            if (jA <= 0) {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                strValueOf = String.valueOf(lValueOf.longValue());
                            } else {
                                strValueOf = null;
                            }
                        } else {
                            strValueOf = null;
                        }
                        if (strValueOf != null) {
                            k3bVar = new k3b(strValueOf, new Integer(i));
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            arrayList2.add(k3bVar);
                        }
                    }
                    Map mapB2 = jk8.b0(arrayList2);
                    ahdVar = f7iVar.a;
                    x6iVar = new x6i(mxfVarV3, f7iVar, mapB2, null);
                    this.y = list;
                    this.z = null;
                    this.x = (byte) 4;
                    if (ahdVar.a(this, x6iVar) != jc3Var) {
                        list2 = list;
                        list2.size();
                        return new m60(new Integer(list2.size()));
                    }
                }
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(ef8Var.a, "Failed to pull smart lists", e2);
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new l60(message, e2);
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ij0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ij0) v((ja3) obj2, (s57) obj)).x(woiVar);
            case 2:
                return ((ij0) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 3:
                return ((ij0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ij0) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((ij0) v((ja3) obj2, (vsb) obj)).x(woiVar);
            case 6:
                return ((ij0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((ij0) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 8:
                return ((ij0) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 9:
                return ((ij0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((ij0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((ij0) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new ij0((byte) 0, ja3Var, this.z, obj2);
            case 1:
                ij0 ij0Var = new ij0((byte) 1, ja3Var, this.z, obj2);
                ij0Var.y = obj;
                return ij0Var;
            case 2:
                ij0 ij0Var2 = new ij0((mp3) obj2, ja3Var, (byte) 2);
                ij0Var2.z = obj;
                return ij0Var2;
            case 3:
                return new ij0((ig7) obj2, ja3Var, (byte) 3);
            case 4:
                ij0 ij0Var3 = new ij0((String) this.z, this.x, (ob8) obj2, ja3Var);
                ij0Var3.y = obj;
                return ij0Var3;
            case 5:
                ij0 ij0Var4 = new ij0((File) obj2, ja3Var, (byte) 5);
                ij0Var4.z = obj;
                return ij0Var4;
            case 6:
                return new ij0((k6b) this.y, (j1d) this.z, (o1d) obj2, ja3Var, (byte) 6);
            case 7:
                ij0 ij0Var5 = new ij0((ixb) obj2, ja3Var, (byte) 7);
                ij0Var5.z = obj;
                return ij0Var5;
            case 8:
                ij0 ij0Var6 = new ij0((kie) obj2, ja3Var, (byte) 8);
                ij0Var6.z = obj;
                return ij0Var6;
            case 9:
                return new ij0((f7i) obj2, ja3Var, (byte) 9);
            case 10:
                return new ij0((odi) obj2, ja3Var, (byte) 10);
            default:
                return new ij0((vdk) this.y, (o78) this.z, (ack) obj2, ja3Var, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:223:0x0551  */
    /* JADX WARN: Code duplicated, block: B:225:0x055f  */
    /* JADX WARN: Code duplicated, block: B:250:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:252:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:256:0x062c  */
    /* JADX WARN: Code duplicated, block: B:258:0x0630  */
    /* JADX WARN: Code duplicated, block: B:260:0x0634  */
    /* JADX WARN: Code duplicated, block: B:262:0x0638  */
    /* JADX WARN: Code duplicated, block: B:264:0x063c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0641  */
    /* JADX WARN: Code duplicated, block: B:266:0x0646  */
    /* JADX WARN: Code duplicated, block: B:268:0x064b  */
    /* JADX WARN: Code duplicated, block: B:301:0x0712  */
    /* JADX WARN: Code duplicated, block: B:303:0x0723  */
    /* JADX WARN: Code duplicated, block: B:304:0x072c  */
    /* JADX WARN: Code duplicated, block: B:330:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:332:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:334:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:336:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:337:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:340:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0240, code lost:
    
        if (defpackage.e77.l(r0, r4, r55) == r1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x056d, code lost:
    
        if (r0.c(r3, r1, r55) == r2) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x06b9, code lost:
    
        if (defpackage.yz.a(r0, r3, r2, null, null, r55, 12) == r10) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x073d, code lost:
    
        if (defpackage.yz.a(r0, r1, r2, null, null, r55, 12) == r10) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0789, code lost:
    
        if (r0 != r2) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f3, code lost:
    
        if (r0.m(r2, r55) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0151, code lost:
    
        if (defpackage.ual.y(r1, r0, r55) == r2) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019a, code lost:
    
        if (r1 == r2) goto L82;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r56) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij0(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij0(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij0(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }
}
