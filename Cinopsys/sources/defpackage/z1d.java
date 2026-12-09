package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class z1d implements Serializable {
    public final Pattern q;

    public z1d(String str, Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((a2d) it.next()).q;
        }
        Pattern patternCompile = Pattern.compile(str, (i & 2) != 0 ? i | 64 : i);
        patternCompile.getClass();
        this.q = patternCompile;
    }

    public static uv5 b(z1d z1dVar, String str) {
        z1dVar.getClass();
        str.getClass();
        if (str.length() >= 0) {
            return new uv5(new d8c(z1dVar, str, (byte) 17), y1d.z);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + str.length());
    }

    public final ol8 a(int i, String str) {
        str.getClass();
        Matcher matcher = this.q.matcher(str);
        matcher.getClass();
        return s06.O(matcher, i, str);
    }

    public final ol8 c(int i, String str) {
        Matcher matcherRegion = this.q.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new ol8(matcherRegion, str);
        }
        return null;
    }

    public final ol8 d(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.q.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new ol8(matcher, charSequence);
        }
        return null;
    }

    public final boolean e(CharSequence charSequence) {
        charSequence.getClass();
        return this.q.matcher(charSequence).matches();
    }

    public final String f(String str, gt5 gt5Var) {
        str.getClass();
        int i = 0;
        ol8 ol8VarA = a(0, str);
        if (ol8VarA == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append((CharSequence) str, i, ol8VarA.b().q);
            sb.append((CharSequence) gt5Var.j(ol8VarA));
            i = ol8VarA.b().t + 1;
            ol8VarA = ol8VarA.d();
            if (i < length) {
            }
            return sb.toString();
        } while (ol8VarA != null);
        sb.append((CharSequence) str, i, length);
        return sb.toString();
    }

    public final String g(String str, String str2) {
        str.getClass();
        String strReplaceAll = this.q.matcher(str).replaceAll(str2);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final List h(String str) {
        str.getClass();
        int iEnd = 0;
        xcg.j1(0);
        Matcher matcher = this.q.matcher(str);
        if (!matcher.find()) {
            return bn1.N(str.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
        } while (matcher.find());
        arrayList.add(str.subSequence(iEnd, str.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.q.toString();
        string.getClass();
        return string;
    }

    public z1d(String str) {
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.q = patternCompile;
    }

    public z1d(String str, a2d a2dVar) {
        int i = a2dVar.q;
        Pattern patternCompile = Pattern.compile(str, (i & 2) != 0 ? i | 64 : i);
        patternCompile.getClass();
        this.q = patternCompile;
    }
}
