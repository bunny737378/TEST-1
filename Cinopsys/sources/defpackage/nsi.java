package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nsi {
    public static final HashMap a = new HashMap();

    static {
        msi.values();
    }

    public static String a(String str, String str2, sj4 sj4Var) {
        String strB;
        String str3;
        String strConcat = str2;
        if (strConcat.startsWith("/")) {
            cw5 cw5Var = new cw5(str);
            cw5Var.z = null;
            strConcat = cw5Var.h().concat(strConcat);
        } else if (!strConcat.startsWith("http://") && !strConcat.startsWith("https://")) {
            strConcat = str.concat(str2);
        }
        LinkedHashMap linkedHashMapC = c(sj4Var);
        StringBuilder sb = new StringBuilder();
        int length = strConcat.length();
        int i = 0;
        while (i < length) {
            int iIndexOf = strConcat.indexOf(123, i);
            if (iIndexOf == -1) {
                sb.append(strConcat.substring(i));
                break;
            }
            sb.append(strConcat.substring(i, iIndexOf));
            int iIndexOf2 = strConcat.indexOf(125, iIndexOf + 2);
            int i2 = iIndexOf2 + 1;
            String strSubstring = strConcat.substring(iIndexOf + 1, iIndexOf2);
            msi msiVar = (msi) a.get(Character.valueOf(strSubstring.charAt(0)));
            if (msiVar == null) {
                msiVar = msi.SIMPLE;
            }
            cc ccVar = new cc(new z42(','), (byte) 14);
            s2g s2gVar = new s2g(new t2g(ccVar, false, a52.e, Integer.MAX_VALUE), strSubstring, (z42) ccVar.t);
            ArrayList arrayList = new ArrayList();
            while (s2gVar.hasNext()) {
                arrayList.add((String) s2gVar.next());
            }
            ListIterator listIterator = Collections.unmodifiableList(arrayList).listIterator();
            boolean z = true;
            while (listIterator.hasNext()) {
                String str4 = (String) listIterator.next();
                boolean zEndsWith = str4.endsWith("*");
                int i3 = (listIterator.nextIndex() != 1 || msiVar.q == null) ? 0 : 1;
                int length2 = str4.length();
                if (zEndsWith) {
                    length2--;
                }
                String strSubstring2 = str4.substring(i3, length2);
                Object objRemove = linkedHashMapC.remove(strSubstring2);
                if (objRemove != null) {
                    if (z) {
                        sb.append(msiVar.t);
                        z = false;
                    } else {
                        sb.append(msiVar.u);
                    }
                    if (objRemove instanceof Iterator) {
                        strB = b(strSubstring2, (Iterator) objRemove, zEndsWith, msiVar);
                    } else if ((objRemove instanceof Iterable) || objRemove.getClass().isArray()) {
                        strB = b(strSubstring2, qsh.v(objRemove).iterator(), zEndsWith, msiVar);
                    } else if (objRemove.getClass().isEnum()) {
                        String string = pa5.b((Enum) objRemove).d;
                        if (string == null) {
                            string = objRemove.toString();
                        }
                        strB = d(strSubstring2, string, msiVar);
                    } else if (mn3.d(objRemove.getClass())) {
                        strB = d(strSubstring2, objRemove.toString(), msiVar);
                    } else {
                        LinkedHashMap linkedHashMapC2 = c(objRemove);
                        if (linkedHashMapC2.isEmpty()) {
                            strB = "";
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            String str5 = "=";
                            if (zEndsWith) {
                                str3 = msiVar.u;
                            } else {
                                if (msiVar.v) {
                                    sb2.append(w42.c.c(strSubstring2));
                                    sb2.append("=");
                                }
                                str5 = ",";
                                str3 = ",";
                            }
                            Iterator it = linkedHashMapC2.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                String str6 = (String) entry.getKey();
                                msi msiVar2 = msi.SIMPLE;
                                String strA = msiVar.a(str6);
                                String strA2 = msiVar.a(entry.getValue().toString());
                                sb2.append(strA);
                                sb2.append(str5);
                                sb2.append(strA2);
                                if (it.hasNext()) {
                                    sb2.append(str3);
                                }
                            }
                            strB = sb2.toString();
                        }
                    }
                    sb.append((Object) strB);
                }
            }
            i = i2;
        }
        cw5.d(linkedHashMapC.entrySet(), sb);
        return sb.toString();
    }

    public static String b(String str, Iterator it, boolean z, msi msiVar) {
        String str2;
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            str2 = msiVar.u;
        } else {
            if (msiVar.v) {
                sb.append(w42.c.c(str));
                sb.append("=");
            }
            str2 = ",";
        }
        while (it.hasNext()) {
            if (z && msiVar.v) {
                sb.append(w42.c.c(str));
                sb.append("=");
            }
            String string = it.next().toString();
            msi msiVar2 = msi.SIMPLE;
            sb.append(msiVar.a(string));
            if (it.hasNext()) {
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    public static LinkedHashMap c(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mn3.e(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null && !mn3.c(value)) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        return linkedHashMap;
    }

    public static String d(String str, String str2, msi msiVar) {
        return msiVar.v ? lra.p(str, "=", msiVar.a(str2)) : msiVar.a(str2);
    }
}
