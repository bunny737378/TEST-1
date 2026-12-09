package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class kn3 {
    public final LinkedHashMap a;

    public kn3(byte b) {
        switch (b) {
            case 2:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            case 3:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public final void a(am9 am9Var) {
        am9Var.getClass();
        byte b = am9Var.a;
        byte b2 = am9Var.b;
        Integer numValueOf = Integer.valueOf(b);
        LinkedHashMap linkedHashMap = this.a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(b2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b2)) + " with " + am9Var);
        }
        treeMap2.put(Integer.valueOf(b2), am9Var);
    }

    public final ln3 b() {
        ln3 ln3Var = new ln3(this.a);
        ick.C0(ln3Var);
        return ln3Var;
    }

    public final void c(String str, Object obj) {
        str.getClass();
        if (obj == null) {
            obj = null;
        } else {
            kg2 kg2VarA = r1d.a(obj.getClass());
            if (!kg2VarA.equals(r1d.a(Boolean.TYPE)) && !kg2VarA.equals(r1d.a(Byte.TYPE)) && !kg2VarA.equals(r1d.a(Integer.TYPE)) && !kg2VarA.equals(r1d.a(Long.TYPE)) && !kg2VarA.equals(r1d.a(Float.TYPE)) && !kg2VarA.equals(r1d.a(Double.TYPE)) && !kg2VarA.equals(r1d.a(String.class)) && !kg2VarA.equals(r1d.a(Boolean[].class)) && !kg2VarA.equals(r1d.a(Byte[].class)) && !kg2VarA.equals(r1d.a(Integer[].class)) && !kg2VarA.equals(r1d.a(Long[].class)) && !kg2VarA.equals(r1d.a(Float[].class)) && !kg2VarA.equals(r1d.a(Double[].class)) && !kg2VarA.equals(r1d.a(String[].class))) {
                if (kg2VarA.equals(r1d.a(boolean[].class))) {
                    obj = sp3.a((boolean[]) obj);
                } else if (kg2VarA.equals(r1d.a(byte[].class))) {
                    obj = sp3.b((byte[]) obj);
                } else if (kg2VarA.equals(r1d.a(int[].class))) {
                    obj = sp3.e((int[]) obj);
                } else if (kg2VarA.equals(r1d.a(long[].class))) {
                    obj = sp3.f((long[]) obj);
                } else if (kg2VarA.equals(r1d.a(float[].class))) {
                    obj = sp3.d((float[]) obj);
                } else {
                    if (!kg2VarA.equals(r1d.a(double[].class))) {
                        fn2.g("Key ", str, " has invalid type ", kg2VarA);
                        return;
                    }
                    obj = sp3.c((double[]) obj);
                }
            }
        }
        this.a.put(str, obj);
    }

    public final void d(HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            c((String) entry.getKey(), entry.getValue());
        }
    }

    public kn3(LinkedHashMap linkedHashMap, xxi xxiVar) {
        xxiVar.getClass();
        this.a = linkedHashMap;
    }
}
