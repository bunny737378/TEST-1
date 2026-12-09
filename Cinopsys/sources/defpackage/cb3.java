package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cb3 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ cb3(v2 v2Var, Float f, boolean z, mx6 mx6Var, t8g t8gVar, et5 et5Var) {
        this.u = v2Var;
        this.v = f;
        this.t = z;
        this.w = mx6Var;
        this.x = t8gVar;
        this.y = et5Var;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0191  */
    /* JADX WARN: Code duplicated, block: B:48:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x020a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0214  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x01cf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0214, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [mp4] */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        m4h m4hVar;
        dh7 dh7Var;
        dh7 dh7Var2;
        float f;
        float fFloatValue;
        ?? arrayList;
        se8 se8Var;
        meg megVarR;
        u54 u54Var;
        se8 se8Var2;
        boolean z = true;
        switch (this.q) {
            case 0:
                eq7 eq7Var = (eq7) this.u;
                f4b f4bVar = eq7Var.o;
                boolean z2 = this.t;
                c9k c9kVar = (c9k) this.v;
                z2h z2hVar = (z2h) this.w;
                c4h c4hVar = (c4h) this.x;
                ana anaVar = (ana) this.y;
                dh7 dh7Var3 = (dh7) obj;
                eq7Var.h = dh7Var3;
                v4h v4hVarE = eq7Var.e();
                if (v4hVarE != null) {
                    v4hVarE.b = dh7Var3;
                }
                if (z2) {
                    if (eq7Var.b() == c76.t) {
                        if (((Boolean) eq7Var.l.getValue()).booleanValue() && ((lp7) c9kVar).c()) {
                            z2hVar.s();
                        } else {
                            z2hVar.m();
                        }
                        eq7Var.m.setValue(Boolean.valueOf(z6e.a0(z2hVar, true)));
                        eq7Var.n.setValue(Boolean.valueOf(z6e.a0(z2hVar, false)));
                        f4bVar.setValue(Boolean.valueOf(h5h.d(c4hVar.b)));
                    } else if (eq7Var.b() == c76.u) {
                        f4bVar.setValue(Boolean.valueOf(z6e.a0(z2hVar, true)));
                    }
                    yy1.n0(eq7Var, c4hVar, anaVar);
                    v4h v4hVarE2 = eq7Var.e();
                    if (v4hVarE2 != null && (m4hVar = eq7Var.e) != null && eq7Var.c() && (dh7Var = v4hVarE2.b) != null && dh7Var.w() && (dh7Var2 = v4hVarE2.c) != null) {
                        u4h u4hVar = v4hVarE2.a;
                        uw uwVar = new uw(dh7Var, (byte) 14);
                        b1d b1dVarW = q6e.W(dh7Var);
                        b1d b1dVarW2 = dh7Var.W(dh7Var2, false);
                        if (e77.i((m4h) m4hVar.a.b.get(), m4hVar)) {
                            m4hVar.b.c(c4hVar, anaVar, u4hVar, uwVar, b1dVarW, b1dVarW2);
                        }
                    }
                }
                return woi.a;
            case 1:
                v2 v2Var = (v2) this.u;
                Float f2 = (Float) this.v;
                boolean z3 = this.t;
                mx6 mx6Var = (mx6) this.w;
                t8g t8gVar = (t8g) this.x;
                et5 et5Var = (et5) this.y;
                ku1 ku1Var = (ku1) obj;
                ku1Var.getClass();
                float fB = ku1Var.b() * 2.0f;
                ArrayList arrayList2 = new ArrayList(rl2.t0(v2Var, 10));
                Iterator it = v2Var.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Float.valueOf(((vl9) it.next()).a));
                }
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ku1Var.q.i() >> 32));
                float fB2 = ku1Var.b() * 2.0f;
                u47 u47VarE = bn1.E(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = u47VarE.iterator();
                while (true) {
                    t47 t47Var = (t47) it2;
                    boolean z4 = z;
                    if (!t47Var.u) {
                        if (f2 != null) {
                            fFloatValue = f2.floatValue();
                            f = fB;
                        } else {
                            double dFloatValue = 0.0d;
                            int i = 0;
                            for (int size = arrayList3.size(); i < size; size = size) {
                                Object obj2 = arrayList3.get(i);
                                i++;
                                dFloatValue += (double) ((Number) arrayList2.get(((Number) obj2).intValue())).floatValue();
                                fB = fB;
                            }
                            f = fB;
                            fFloatValue = (float) dFloatValue;
                        }
                        if (arrayList3.isEmpty() || fFloatValue <= 0.0f) {
                            arrayList = mp4.q;
                        } else {
                            float size2 = fIntBitsToFloat - ((arrayList3.size() - 1) * f);
                            if (size2 < 0.0f) {
                                size2 = 0.0f;
                            }
                            ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                            int size3 = arrayList3.size();
                            int i2 = 0;
                            while (i2 < size3) {
                                Object obj3 = arrayList3.get(i2);
                                i2++;
                                arrayList4.add(Float.valueOf(Math.max((((Number) arrayList2.get(((Number) obj3).intValue())).floatValue() * size2) / fFloatValue, fB2)));
                            }
                            ArrayList arrayList5 = new ArrayList(arrayList4);
                            if (ql2.o1(arrayList5) > size2) {
                                t47 t47Var2 = (t47) bn1.E(arrayList5).iterator();
                                if (!t47Var2.u) {
                                    w46.b();
                                    return null;
                                }
                                int iNextInt = t47Var2.nextInt();
                                if (t47Var2.u) {
                                    float fFloatValue2 = ((Number) arrayList5.get(iNextInt)).floatValue();
                                    do {
                                        int iNextInt2 = t47Var2.nextInt();
                                        float fFloatValue3 = ((Number) arrayList5.get(iNextInt2)).floatValue();
                                        if (Float.compare(fFloatValue2, fFloatValue3) < 0) {
                                            iNextInt = iNextInt2;
                                            fFloatValue2 = fFloatValue3;
                                        }
                                    } while (t47Var2.u);
                                }
                                ArrayList arrayList6 = new ArrayList();
                                int size4 = arrayList5.size();
                                int i3 = 0;
                                int i4 = 0;
                                while (i4 < size4) {
                                    Object obj4 = arrayList5.get(i4);
                                    i4++;
                                    int i5 = i3 + 1;
                                    if (i3 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    ((Number) obj4).floatValue();
                                    if (i3 != iNextInt) {
                                        arrayList6.add(obj4);
                                    }
                                    i3 = i5;
                                }
                                arrayList5.set(iNextInt, Float.valueOf(size2 - ql2.o1(arrayList6)));
                            }
                            ArrayList arrayList7 = new ArrayList(rl2.t0(arrayList3, 10));
                            int size5 = arrayList3.size();
                            float f3 = 0.0f;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size5) {
                                Object obj5 = arrayList3.get(i7);
                                i7++;
                                int i8 = i6 + 1;
                                if (i6 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                int iIntValue = ((Number) obj5).intValue();
                                ArrayList arrayList8 = arrayList5;
                                float fMin = Math.min(((Number) arrayList5.get(i6)).floatValue() + f3, fIntBitsToFloat);
                                wl9 wl9Var = new wl9(f3, fMin, iIntValue);
                                f3 = fMin + f;
                                arrayList7.add(wl9Var);
                                arrayList5 = arrayList8;
                                i6 = i8;
                            }
                            arrayList = new ArrayList();
                            int size6 = arrayList7.size();
                            int i9 = 0;
                            while (i9 < size6) {
                                Object obj6 = arrayList7.get(i9);
                                i9++;
                                wl9 wl9Var2 = (wl9) obj6;
                                if (wl9Var2.c > wl9Var2.b) {
                                    arrayList.add(obj6);
                                }
                            }
                        }
                        return ku1Var.a(new i21(ku1Var.q.getLayoutDirection() == eh7.t ? z4 : false, z3, v2Var, f2, mx6Var, t8gVar, et5Var, (List) arrayList));
                    }
                    Object next = t47Var.next();
                    if (((Number) arrayList2.get(((Number) next).intValue())).floatValue() > 0.0f) {
                        arrayList3.add(next);
                    }
                    z = z4;
                }
                break;
            case 2:
                boolean z5 = this.t;
                aca acaVar = (aca) this.u;
                String str = (String) this.v;
                String str2 = (String) this.w;
                Map map = (Map) this.x;
                gt5 gt5Var = (gt5) this.y;
                mob mobVar = (mob) obj;
                mobVar.getClass();
                if (z5) {
                    ((pq6) acaVar.j).n(ual.a0(str));
                }
                ((lb5) acaVar.h).h();
                ((fsc) acaVar.g).k(str2, map, k2g.F(mobVar.c));
                y9e y9eVar = (y9e) acaVar.k;
                JSONObject jSONObject = mobVar.c;
                jSONObject.getClass();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dimensions");
                Object objOpt = jSONObject.opt("as_of");
                Number number = objOpt instanceof Number ? (Number) objOpt : null;
                if (jSONObjectOptJSONObject != null) {
                    if (number != null) {
                        String string = new JSONObject().put("dimensions", jSONObjectOptJSONObject).put("as_of", number.longValue()).toString();
                        string.getClass();
                        try {
                            wa7 wa7VarD = hc7.a.d(string);
                            pb7 pb7Var = wa7VarD instanceof pb7 ? (pb7) wa7VarD : null;
                            if (pb7Var == null) {
                                se8 se8Var3 = se8.WARN;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.w("[Purchases] - " + se8Var3.name(), "The stored subscriber dimensions are not a JSON object, so they are ignored.");
                                }
                            } else {
                                if (pb7Var.containsKey("as_of")) {
                                    megVarR = s6e.R(pb7Var);
                                } else {
                                    se8 se8Var4 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var4) <= 0) {
                                        q8k.i(se8Var4, new StringBuilder("[Purchases] - "), "Ignoring subscriber dimensions stored without a timestamp by an earlier SDK version.");
                                    }
                                }
                                if (megVarR != null) {
                                    synchronized (y9eVar.u) {
                                        u54Var = (u54) y9eVar.t;
                                        synchronized (u54Var) {
                                            u54Var.a.edit().putString(((String) u54Var.p.getValue()) + '.' + str2, string).apply();
                                        }
                                    }
                                    se8Var2 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var2) <= 0) {
                                        Log.d(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Stored " + megVarR.a.size() + " subscriber dimension(s) as of " + megVarR.b + " from the purchase response.");
                                    }
                                }
                            }
                        } catch (o9e e) {
                            se8 se8Var5 = se8.WARN;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.w(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), "The stored subscriber dimensions can't be read, so they are ignored: " + e);
                            }
                        }
                        megVarR = null;
                        if (megVarR != null) {
                            synchronized (y9eVar.u) {
                                u54Var = (u54) y9eVar.t;
                                synchronized (u54Var) {
                                    u54Var.a.edit().putString(((String) u54Var.p.getValue()) + '.' + str2, string).apply();
                                    se8Var2 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var2) <= 0) {
                                        Log.d(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Stored " + megVarR.a.size() + " subscriber dimension(s) as of " + megVarR.b + " from the purchase response.");
                                    }
                                }
                            }
                        }
                    } else {
                        se8Var = se8.WARN;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.w("[Purchases] - " + se8Var.name(), "Ignoring the purchase response's subscriber dimensions: it needs both 'dimensions' and 'as_of'.");
                        }
                    }
                    break;
                } else if (number != null) {
                    se8Var = se8.WARN;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.w("[Purchases] - " + se8Var.name(), "Ignoring the purchase response's subscriber dimensions: it needs both 'dimensions' and 'as_of'.");
                    }
                }
                gy0 gy0Var = (gy0) acaVar.e;
                pl3 pl3Var = mobVar.a;
                ((u54) gy0Var.t).c(pl3Var, str2);
                ((fsc) gy0Var.u).l(pl3Var, str2);
                gy0Var.B(pl3Var, str2);
                gt5Var.j(mobVar);
                return woi.a;
            case 3:
                List list = (List) this.u;
                gt5 gt5Var2 = (gt5) this.v;
                a6a a6aVar = (a6a) this.w;
                boolean z6 = this.t;
                ut5 ut5Var = (ut5) this.x;
                ut5 ut5Var2 = (ut5) this.y;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(list.size(), new uib(new nwb((byte) 3), list, (byte) 4), new w7a(list, (byte) 10), new cz2(802480018, true, new y08(list, gt5Var2, a6aVar, z6, ut5Var, ut5Var2)));
                return woi.a;
            default:
                List list2 = (List) this.u;
                ut5 ut5Var3 = (ut5) this.v;
                ut5 ut5Var4 = (ut5) this.w;
                gt5 gt5Var3 = (gt5) this.x;
                boolean z7 = this.t;
                gt5 gt5Var4 = (gt5) this.y;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                iyb iybVar = iyb.z;
                mn7Var2.u0(list2.size(), new w7a(list2), new w7a(list2, (byte) 15), new cz2(802480018, true, new y08(list2, ut5Var3, ut5Var4, gt5Var3, z7, gt5Var4)));
                return woi.a;
        }
    }

    public /* synthetic */ cb3(eq7 eq7Var, boolean z, c9k c9kVar, z2h z2hVar, c4h c4hVar, ana anaVar) {
        this.u = eq7Var;
        this.t = z;
        this.v = c9kVar;
        this.w = z2hVar;
        this.x = c4hVar;
        this.y = anaVar;
    }

    public /* synthetic */ cb3(List list, gt5 gt5Var, a6a a6aVar, boolean z, ut5 ut5Var, ut5 ut5Var2) {
        this.u = list;
        this.v = gt5Var;
        this.w = a6aVar;
        this.t = z;
        this.x = ut5Var;
        this.y = ut5Var2;
    }

    public /* synthetic */ cb3(List list, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, boolean z, gt5 gt5Var2) {
        this.u = list;
        this.v = ut5Var;
        this.w = ut5Var2;
        this.x = gt5Var;
        this.t = z;
        this.y = gt5Var2;
    }

    public /* synthetic */ cb3(boolean z, aca acaVar, String str, String str2, Map map, gt5 gt5Var) {
        this.t = z;
        this.u = acaVar;
        this.v = str;
        this.w = str2;
        this.x = map;
        this.y = gt5Var;
    }
}
