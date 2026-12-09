package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oa7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;
    public final boolean f;
    public final ig2 g;
    public final boolean h;
    public final short i;

    /* JADX WARN: Multi-variable type inference failed */
    public oa7(boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, ig2 ig2Var, boolean z5, int i) {
        str.getClass();
        str2.getClass();
        ig2Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
        this.e = str2;
        this.f = z4;
        this.g = ig2Var;
        this.h = z5;
        this.i = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb.append(this.a);
        sb.append(", ignoreUnknownKeys=");
        sb.append(this.b);
        sb.append(", isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=");
        sb.append(this.c);
        sb.append(", prettyPrintIndent='");
        sb.append(this.d);
        sb.append("', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='");
        sb.append(this.e);
        sb.append("', allowSpecialFloatingPointValues=false, useAlternativeNames=");
        sb.append(this.f);
        sb.append(", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=");
        sb.append(this.g);
        sb.append(", exceptionsWithDebugInfo=");
        sb.append(this.h);
        sb.append(", maxNestingDepth=");
        return cg5.o(sb, this.i, ')');
    }
}
