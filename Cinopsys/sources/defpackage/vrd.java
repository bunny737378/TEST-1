package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class vrd extends y2 {
    public final kg2 a;
    public final List b;
    public final zj7 c;
    public final Map d;
    public final LinkedHashMap e;

    public vrd(String str, kg2 kg2Var, kg2[] kg2VarArr, id7[] id7VarArr) {
        this.a = kg2Var;
        this.b = mp4.q;
        this.c = e77.H(ip7.t, new f6a((Object) str, (Object) this, (byte) 9));
        if (kg2VarArr.length != id7VarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + kg2Var.d() + " should be marked @Serializable");
        }
        int iMin = Math.min(kg2VarArr.length, id7VarArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new k3b(kg2VarArr[i], id7VarArr[i]));
        }
        Map mapB0 = jk8.b0(arrayList);
        this.d = mapB0;
        Set<Map.Entry> setEntrySet = mapB0.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strA = ((id7) entry.getValue()).e().a();
            Object obj = linkedHashMap.get(strA);
            if (obj == null) {
                linkedHashMap.containsKey(strA);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.a);
                sb.append("' have the same serial name '");
                sb.append(strA);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strA, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (id7) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
    }

    @Override // defpackage.id7
    public final i9e e() {
        return (i9e) this.c.getValue();
    }

    @Override // defpackage.y2
    public final id7 f(h13 h13Var, String str) {
        id7 id7Var = (id7) this.e.get(str);
        if (id7Var != null) {
            return id7Var;
        }
        bm2 bm2VarB = h13Var.b();
        bm2VarB.getClass();
        kg2 kg2Var = this.a;
        kg2Var.getClass();
        Map map = (Map) ((Map) bm2VarB.w).get(kg2Var);
        id7 id7Var2 = map != null ? (id7) map.get(str) : null;
        if (!(id7Var2 instanceof id7)) {
            id7Var2 = null;
        }
        if (id7Var2 != null) {
            return id7Var2;
        }
        Object obj = ((Map) bm2VarB.x).get(kg2Var);
        gt5 gt5Var = bki.K(1, obj) ? (gt5) obj : null;
        if (gt5Var != null) {
            return (id7) gt5Var.j(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // defpackage.y2
    public final id7 g(yp4 yp4Var, Object obj) {
        id7 id7Var;
        obj.getClass();
        id7 id7Var2 = (id7) this.d.get(r1d.a(obj.getClass()));
        if (id7Var2 != null) {
            id7Var = id7Var2;
        } else {
            bm2 bm2VarB = yp4Var.b();
            bm2VarB.getClass();
            kg2 kg2Var = this.a;
            kg2Var.getClass();
            if (kg2Var.e(obj)) {
                Map map = (Map) ((Map) bm2VarB.u).get(kg2Var);
                id7 id7Var3 = map != null ? (id7) map.get(r1d.a(obj.getClass())) : null;
                id7Var = id7Var3 instanceof id7 ? id7Var3 : null;
                if (id7Var == null) {
                    Object obj2 = ((Map) bm2VarB.v).get(kg2Var);
                    gt5 gt5Var = bki.K(1, obj2) ? (gt5) obj2 : null;
                    if (gt5Var != null) {
                        id7Var = (id7) gt5Var.j(obj);
                    } else {
                        id7Var = null;
                    }
                }
            } else {
                id7Var = null;
            }
        }
        if (id7Var != null) {
            return id7Var;
        }
        return null;
    }

    @Override // defpackage.y2
    public final kg2 h() {
        return this.a;
    }

    public vrd(String str, kg2 kg2Var, kg2[] kg2VarArr, id7[] id7VarArr, Annotation[] annotationArr) {
        this(str, kg2Var, kg2VarArr, id7VarArr);
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }
}
