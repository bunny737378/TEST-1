package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class ol8 {
    public final Matcher a;
    public final CharSequence b;
    public final nl8 c;
    public ml8 d;

    public ol8(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new nl8(this, (byte) 0);
    }

    public final List a() {
        ml8 ml8Var = this.d;
        if (ml8Var == null) {
            ml8Var = new ml8(this);
            this.d = ml8Var;
        }
        ml8Var.getClass();
        return ml8Var;
    }

    public final u47 b() {
        Matcher matcher = this.a;
        return zsk.b0(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.a.group();
        strGroup.getClass();
        return strGroup;
    }

    public final ol8 d() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return s06.O(matcher2, iEnd, charSequence);
    }
}
