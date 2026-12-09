package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class vl6 extends u {
    public static final Pattern[][] e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style|textarea)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style|textarea)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|search|section|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};
    public final Pattern b;
    public final ul6 a = new ul6();
    public boolean c = false;
    public dm d = new dm((byte) 2);

    public vl6(Pattern pattern) {
        this.b = pattern;
    }

    @Override // defpackage.u
    public final void a(v1g v1gVar) {
        dm dmVar = this.d;
        CharSequence charSequence = v1gVar.a;
        StringBuilder sb = (StringBuilder) dmVar.b;
        if (dmVar.a != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        dmVar.a++;
        Pattern pattern = this.b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.c = true;
    }

    @Override // defpackage.u
    public final void e() {
        this.a.g = ((StringBuilder) this.d.b).toString();
        this.d = null;
    }

    @Override // defpackage.u
    public final aj1 f() {
        return this.a;
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        if (this.c) {
            return null;
        }
        if (de4Var.i && this.b == null) {
            return null;
        }
        return bj1.a(de4Var.c);
    }
}
