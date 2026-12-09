package j$.time.format;

import j$.time.DateTimeException;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_LOCAL_DATE;
    public static final DateTimeFormatter RFC_1123_DATE_TIME;
    public static final DateTimeFormatter f;
    public static final DateTimeFormatter g;
    public static final DateTimeFormatter h;
    public final d a;
    public final Locale b;
    public final DecimalStyle c;
    public final c0 d;
    public final j$.time.chrono.p e;

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        ChronoField chronoField = ChronoField.YEAR;
        SignStyle signStyle = SignStyle.EXCEEDS_PAD;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral = dateTimeFormatterBuilder.appendValue(chronoField, 4, 10, signStyle).appendLiteral('-');
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral2 = dateTimeFormatterBuilderAppendLiteral.appendValue(chronoField2, 2).appendLiteral('-');
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue = dateTimeFormatterBuilderAppendLiteral2.appendValue(chronoField3, 2);
        c0 c0Var = c0.STRICT;
        j$.time.chrono.p pVar = j$.time.chrono.p.d;
        DateTimeFormatter dateTimeFormatterM = dateTimeFormatterBuilderAppendValue.m(c0Var, pVar);
        ISO_LOCAL_DATE = dateTimeFormatterM;
        DateTimeFormatterBuilder caseInsensitive = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive.a(dateTimeFormatterM);
        caseInsensitive.appendOffsetId().m(c0Var, pVar);
        DateTimeFormatterBuilder caseInsensitive2 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive2.a(dateTimeFormatterM);
        caseInsensitive2.l();
        caseInsensitive2.appendOffsetId().m(c0Var, pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        ChronoField chronoField4 = ChronoField.HOUR_OF_DAY;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral3 = dateTimeFormatterBuilder2.appendValue(chronoField4, 2).appendLiteral(':');
        ChronoField chronoField5 = ChronoField.MINUTE_OF_HOUR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue2 = dateTimeFormatterBuilderAppendLiteral3.appendValue(chronoField5, 2);
        dateTimeFormatterBuilderAppendValue2.l();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral4 = dateTimeFormatterBuilderAppendValue2.appendLiteral(':');
        ChronoField chronoField6 = ChronoField.SECOND_OF_MINUTE;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue3 = dateTimeFormatterBuilderAppendLiteral4.appendValue(chronoField6, 2);
        dateTimeFormatterBuilderAppendValue3.l();
        dateTimeFormatterBuilderAppendValue3.b(ChronoField.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterM2 = dateTimeFormatterBuilderAppendValue3.m(c0Var, null);
        f = dateTimeFormatterM2;
        DateTimeFormatterBuilder caseInsensitive3 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive3.a(dateTimeFormatterM2);
        caseInsensitive3.appendOffsetId().m(c0Var, null);
        DateTimeFormatterBuilder caseInsensitive4 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive4.a(dateTimeFormatterM2);
        caseInsensitive4.l();
        caseInsensitive4.appendOffsetId().m(c0Var, null);
        DateTimeFormatterBuilder caseInsensitive5 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive5.a(dateTimeFormatterM);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral5 = caseInsensitive5.appendLiteral('T');
        dateTimeFormatterBuilderAppendLiteral5.a(dateTimeFormatterM2);
        DateTimeFormatter dateTimeFormatterM3 = dateTimeFormatterBuilderAppendLiteral5.m(c0Var, pVar);
        g = dateTimeFormatterM3;
        DateTimeFormatterBuilder caseInsensitive6 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive6.a(dateTimeFormatterM3);
        q qVar = q.LENIENT;
        caseInsensitive6.c(qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffsetId = caseInsensitive6.appendOffsetId();
        q qVar2 = q.STRICT;
        dateTimeFormatterBuilderAppendOffsetId.c(qVar2);
        DateTimeFormatter dateTimeFormatterM4 = dateTimeFormatterBuilderAppendOffsetId.m(c0Var, pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder3 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder3.a(dateTimeFormatterM4);
        dateTimeFormatterBuilder3.l();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral6 = dateTimeFormatterBuilder3.appendLiteral('[');
        q qVar3 = q.SENSITIVE;
        dateTimeFormatterBuilderAppendLiteral6.c(qVar3);
        j$.time.f fVar = DateTimeFormatterBuilder.h;
        dateTimeFormatterBuilderAppendLiteral6.c(new t(fVar, "ZoneRegionId()"));
        dateTimeFormatterBuilderAppendLiteral6.appendLiteral(']').m(c0Var, pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder4 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder4.a(dateTimeFormatterM3);
        dateTimeFormatterBuilder4.l();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffsetId2 = dateTimeFormatterBuilder4.appendOffsetId();
        dateTimeFormatterBuilderAppendOffsetId2.l();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral7 = dateTimeFormatterBuilderAppendOffsetId2.appendLiteral('[');
        dateTimeFormatterBuilderAppendLiteral7.c(qVar3);
        dateTimeFormatterBuilderAppendLiteral7.c(new t(fVar, "ZoneRegionId()"));
        dateTimeFormatterBuilderAppendLiteral7.appendLiteral(']').m(c0Var, pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue4 = new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(chronoField, 4, 10, signStyle).appendLiteral('-').appendValue(ChronoField.DAY_OF_YEAR, 3);
        dateTimeFormatterBuilderAppendValue4.l();
        dateTimeFormatterBuilderAppendValue4.appendOffsetId().m(c0Var, pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue5 = new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(j$.time.temporal.h.c, 4, 10, signStyle);
        dateTimeFormatterBuilderAppendValue5.d("-W");
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral8 = dateTimeFormatterBuilderAppendValue5.appendValue(j$.time.temporal.h.b, 2).appendLiteral('-');
        ChronoField chronoField7 = ChronoField.DAY_OF_WEEK;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue6 = dateTimeFormatterBuilderAppendLiteral8.appendValue(chronoField7, 1);
        dateTimeFormatterBuilderAppendValue6.l();
        dateTimeFormatterBuilderAppendValue6.appendOffsetId().m(c0Var, pVar);
        DateTimeFormatterBuilder caseInsensitive7 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive7.getClass();
        caseInsensitive7.c(new g());
        h = caseInsensitive7.m(c0Var, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue7 = new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(chronoField, 4).appendValue(chronoField2, 2).appendValue(chronoField3, 2);
        dateTimeFormatterBuilderAppendValue7.l();
        dateTimeFormatterBuilderAppendValue7.c(qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffset = dateTimeFormatterBuilderAppendValue7.appendOffset("+HHMMss", "Z");
        dateTimeFormatterBuilderAppendOffset.c(qVar2);
        dateTimeFormatterBuilderAppendOffset.m(c0Var, pVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        DateTimeFormatterBuilder caseInsensitive8 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive8.c(qVar);
        caseInsensitive8.l();
        caseInsensitive8.g(chronoField7, map);
        caseInsensitive8.d(", ");
        caseInsensitive8.k();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral9 = caseInsensitive8.appendValue(chronoField3, 1, 2, SignStyle.NOT_NEGATIVE).appendLiteral(' ');
        dateTimeFormatterBuilderAppendLiteral9.g(chronoField2, map2);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue8 = dateTimeFormatterBuilderAppendLiteral9.appendLiteral(' ').appendValue(chronoField, 4).appendLiteral(' ').appendValue(chronoField4, 2).appendLiteral(':').appendValue(chronoField5, 2);
        dateTimeFormatterBuilderAppendValue8.l();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue9 = dateTimeFormatterBuilderAppendValue8.appendLiteral(':').appendValue(chronoField6, 2);
        dateTimeFormatterBuilderAppendValue9.k();
        RFC_1123_DATE_TIME = dateTimeFormatterBuilderAppendValue9.appendLiteral(' ').appendOffset("+HHMM", "GMT").m(c0.SMART, pVar);
    }

    public DateTimeFormatter(d dVar, Locale locale, DecimalStyle decimalStyle, c0 c0Var, j$.time.chrono.p pVar) {
        this.a = dVar;
        Objects.requireNonNull(locale, "locale");
        this.b = locale;
        Objects.requireNonNull(decimalStyle, "decimalStyle");
        this.c = decimalStyle;
        Objects.requireNonNull(c0Var, "resolverStyle");
        this.d = c0Var;
        this.e = pVar;
    }

    public static DateTimeFormatter ofLocalizedDate(FormatStyle formatStyle) {
        Objects.requireNonNull(formatStyle, "dateStyle");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.c(new i(formatStyle, null));
        return dateTimeFormatterBuilder.m(c0.SMART, j$.time.chrono.p.d);
    }

    public static DateTimeFormatter ofLocalizedTime(FormatStyle formatStyle) {
        Objects.requireNonNull(formatStyle, "timeStyle");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.c(new i(null, formatStyle));
        return dateTimeFormatterBuilder.m(c0.SMART, j$.time.chrono.p.d);
    }

    public static DateTimeFormatter ofPattern(String str, Locale locale) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.f(str);
        return dateTimeFormatterBuilder.n(locale, c0.SMART, null);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:124:0x0307  */
    /* JADX WARN: Code duplicated, block: B:125:0x0332  */
    /* JADX WARN: Code duplicated, block: B:159:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0246  */
    /* JADX WARN: Code duplicated, block: B:92:0x026a  */
    public final b0 a(CharSequence charSequence) {
        ChronoField chronoField;
        boolean zContainsKey;
        Map map;
        j$.time.q qVar;
        j$.time.q qVar2;
        TemporalField temporalField;
        ChronoField chronoField2;
        TemporalField temporalField2;
        int i = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        v vVar = new v(this);
        int iB = this.a.B(vVar, charSequence, parsePosition.getIndex());
        if (iB < 0) {
            parsePosition.setErrorIndex(~iB);
            vVar = null;
        } else {
            parsePosition.setIndex(iB);
        }
        if (vVar == null || parsePosition.getErrorIndex() >= 0 || parsePosition.getIndex() < charSequence.length()) {
            String string = charSequence.length() > 64 ? charSequence.subSequence(0, 64).toString() + "..." : charSequence.toString();
            if (parsePosition.getErrorIndex() >= 0) {
                String str = "Text '" + string + "' could not be parsed at index " + parsePosition.getErrorIndex();
                parsePosition.getErrorIndex();
                throw new DateTimeParseException(str, charSequence);
            }
            String str2 = "Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
            parsePosition.getIndex();
            throw new DateTimeParseException(str2, charSequence);
        }
        b0 b0VarC = vVar.c();
        b0VarC.c = vVar.d();
        ZoneId zoneId = b0VarC.b;
        if (zoneId == null) {
            zoneId = null;
        }
        b0VarC.b = zoneId;
        b0VarC.e = this.d;
        b0VarC.r();
        b0VarC.z(b0VarC.c.R(b0VarC.a, b0VarC.e));
        b0VarC.v();
        if (((HashMap) b0VarC.a).size() > 0) {
            loop0: while (i < 50) {
                Iterator it = ((HashMap) b0VarC.a).entrySet().iterator();
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    temporalField2 = (TemporalField) ((Map.Entry) it.next()).getKey();
                    TemporalAccessor temporalAccessorH = temporalField2.H(b0VarC.a, b0VarC, b0VarC.e);
                    if (temporalAccessorH != null) {
                        if (temporalAccessorH instanceof ChronoZonedDateTime) {
                            ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) temporalAccessorH;
                            ZoneId zoneId2 = b0VarC.b;
                            if (zoneId2 == null) {
                                b0VarC.b = chronoZonedDateTime.J();
                            } else if (!zoneId2.equals(chronoZonedDateTime.J())) {
                                throw new DateTimeException("ChronoZonedDateTime must use the effective parsed zone: " + b0VarC.b);
                            }
                            temporalAccessorH = chronoZonedDateTime.x();
                        }
                        if (temporalAccessorH instanceof ChronoLocalDateTime) {
                            ChronoLocalDateTime chronoLocalDateTime = (ChronoLocalDateTime) temporalAccessorH;
                            b0VarC.w(chronoLocalDateTime.toLocalTime(), j$.time.q.d);
                            b0VarC.z(chronoLocalDateTime.m());
                            break;
                        }
                        if (temporalAccessorH instanceof ChronoLocalDate) {
                            b0VarC.z((ChronoLocalDate) temporalAccessorH);
                            break;
                        }
                        if (temporalAccessorH instanceof LocalTime) {
                            b0VarC.w((LocalTime) temporalAccessorH, j$.time.q.d);
                            break;
                        }
                        j$.time.h.a("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                        return null;
                    }
                } while (((HashMap) b0VarC.a).containsKey(temporalField2));
                i++;
            }
            if (i == 50) {
                j$.time.h.a("One of the parsed fields has an incorrectly implemented resolve method");
                return null;
            }
            if (i > 0) {
                b0VarC.r();
                b0VarC.z(b0VarC.c.R(b0VarC.a, b0VarC.e));
                b0VarC.v();
            }
        }
        long j = 1000000;
        if (b0VarC.g == null) {
            Map map2 = b0VarC.a;
            ChronoField chronoField3 = ChronoField.MILLI_OF_SECOND;
            boolean zContainsKey2 = ((HashMap) map2).containsKey(chronoField3);
            Map map3 = b0VarC.a;
            if (zContainsKey2) {
                long jLongValue = ((Long) ((HashMap) map3).remove(chronoField3)).longValue();
                Map map4 = b0VarC.a;
                ChronoField chronoField4 = ChronoField.MICRO_OF_SECOND;
                boolean zContainsKey3 = ((HashMap) map4).containsKey(chronoField4);
                Map map5 = b0VarC.a;
                if (zContainsKey3) {
                    long jLongValue2 = (((Long) ((HashMap) map5).get(chronoField4)).longValue() % 1000) + (jLongValue * 1000);
                    b0VarC.A(chronoField3, chronoField4, Long.valueOf(jLongValue2));
                    ((HashMap) b0VarC.a).remove(chronoField4);
                    ((HashMap) b0VarC.a).put(ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue2 * 1000));
                } else {
                    ((HashMap) map5).put(ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue * 1000000));
                }
            } else {
                ChronoField chronoField5 = ChronoField.MICRO_OF_SECOND;
                if (((HashMap) map3).containsKey(chronoField5)) {
                    ((HashMap) b0VarC.a).put(ChronoField.NANO_OF_SECOND, Long.valueOf(((Long) ((HashMap) b0VarC.a).remove(chronoField5)).longValue() * 1000));
                }
            }
            Map map6 = b0VarC.a;
            ChronoField chronoField6 = ChronoField.HOUR_OF_DAY;
            Long l = (Long) ((HashMap) map6).get(chronoField6);
            if (l != null) {
                Map map7 = b0VarC.a;
                ChronoField chronoField7 = ChronoField.MINUTE_OF_HOUR;
                Long l2 = (Long) ((HashMap) map7).get(chronoField7);
                Map map8 = b0VarC.a;
                ChronoField chronoField8 = ChronoField.SECOND_OF_MINUTE;
                Long l3 = (Long) ((HashMap) map8).get(chronoField8);
                Map map9 = b0VarC.a;
                ChronoField chronoField9 = ChronoField.NANO_OF_SECOND;
                Long l4 = (Long) ((HashMap) map9).get(chronoField9);
                if (l2 != null ? l3 != null || l4 == null : l3 == null && l4 == null) {
                    b0VarC.u(l.longValue(), l2 != null ? l2.longValue() : 0L, l3 != null ? l3.longValue() : 0L, l4 != null ? l4.longValue() : 0L);
                    ((HashMap) b0VarC.a).remove(chronoField6);
                    ((HashMap) b0VarC.a).remove(chronoField7);
                    ((HashMap) b0VarC.a).remove(chronoField8);
                    ((HashMap) b0VarC.a).remove(chronoField9);
                } else {
                    j = 1000000;
                }
            }
            if (b0VarC.e != c0.LENIENT && ((HashMap) b0VarC.a).size() > 0) {
                for (Map.Entry entry : ((HashMap) b0VarC.a).entrySet()) {
                    temporalField = (TemporalField) entry.getKey();
                    if (temporalField instanceof ChronoField) {
                        chronoField2 = (ChronoField) temporalField;
                        if (chronoField2.Y()) {
                            chronoField2.X(((Long) entry.getValue()).longValue());
                        }
                    }
                }
            }
        } else if (b0VarC.e != c0.LENIENT) {
            while (r0.hasNext()) {
                temporalField = (TemporalField) entry.getKey();
                if (temporalField instanceof ChronoField) {
                    chronoField2 = (ChronoField) temporalField;
                    if (chronoField2.Y()) {
                        chronoField2.X(((Long) entry.getValue()).longValue());
                    }
                }
            }
        }
        ChronoLocalDate chronoLocalDate = b0VarC.f;
        if (chronoLocalDate != null) {
            b0VarC.q(chronoLocalDate);
        }
        LocalTime localTime = b0VarC.g;
        if (localTime != null) {
            b0VarC.q(localTime);
            if (b0VarC.f != null && ((HashMap) b0VarC.a).size() > 0) {
                b0VarC.q(b0VarC.f.K(b0VarC.g));
            }
        }
        ChronoLocalDate chronoLocalDate2 = b0VarC.f;
        if (chronoLocalDate2 != null && b0VarC.g != null && (qVar = b0VarC.h) != (qVar2 = j$.time.q.d)) {
            b0VarC.f = chronoLocalDate2.Q(qVar);
            b0VarC.h = qVar2;
        }
        if (b0VarC.g == null) {
            if (((HashMap) b0VarC.a).containsKey(ChronoField.INSTANT_SECONDS)) {
                Map map10 = b0VarC.a;
                chronoField = ChronoField.NANO_OF_SECOND;
                zContainsKey = ((HashMap) map10).containsKey(chronoField);
                map = b0VarC.a;
                if (zContainsKey) {
                    long jLongValue3 = ((Long) ((HashMap) map).get(chronoField)).longValue();
                    ((HashMap) b0VarC.a).put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue3 / 1000));
                    ((HashMap) b0VarC.a).put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue3 / j));
                } else {
                    ((HashMap) map).put(chronoField, 0L);
                    ((HashMap) b0VarC.a).put(ChronoField.MICRO_OF_SECOND, 0L);
                    ((HashMap) b0VarC.a).put(ChronoField.MILLI_OF_SECOND, 0L);
                }
            } else if (((HashMap) b0VarC.a).containsKey(ChronoField.SECOND_OF_DAY)) {
                Map map11 = b0VarC.a;
                chronoField = ChronoField.NANO_OF_SECOND;
                zContainsKey = ((HashMap) map11).containsKey(chronoField);
                map = b0VarC.a;
                if (zContainsKey) {
                    long jLongValue4 = ((Long) ((HashMap) map).get(chronoField)).longValue();
                    ((HashMap) b0VarC.a).put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue4 / 1000));
                    ((HashMap) b0VarC.a).put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue4 / j));
                } else {
                    ((HashMap) map).put(chronoField, 0L);
                    ((HashMap) b0VarC.a).put(ChronoField.MICRO_OF_SECOND, 0L);
                    ((HashMap) b0VarC.a).put(ChronoField.MILLI_OF_SECOND, 0L);
                }
            } else if (((HashMap) b0VarC.a).containsKey(ChronoField.SECOND_OF_MINUTE)) {
                Map map12 = b0VarC.a;
                chronoField = ChronoField.NANO_OF_SECOND;
                zContainsKey = ((HashMap) map12).containsKey(chronoField);
                map = b0VarC.a;
                if (zContainsKey) {
                    long jLongValue5 = ((Long) ((HashMap) map).get(chronoField)).longValue();
                    ((HashMap) b0VarC.a).put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue5 / 1000));
                    ((HashMap) b0VarC.a).put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue5 / j));
                } else {
                    ((HashMap) map).put(chronoField, 0L);
                    ((HashMap) b0VarC.a).put(ChronoField.MICRO_OF_SECOND, 0L);
                    ((HashMap) b0VarC.a).put(ChronoField.MILLI_OF_SECOND, 0L);
                }
            }
        }
        if (b0VarC.f != null && b0VarC.g != null) {
            Long l5 = (Long) ((HashMap) b0VarC.a).get(ChronoField.OFFSET_SECONDS);
            if (l5 != null) {
                ((HashMap) b0VarC.a).put(ChronoField.INSTANT_SECONDS, Long.valueOf(b0VarC.f.K(b0VarC.g).G(ZoneOffset.ofTotalSeconds(l5.intValue())).W()));
                return b0VarC;
            }
            if (b0VarC.b != null) {
                ((HashMap) b0VarC.a).put(ChronoField.INSTANT_SECONDS, Long.valueOf(b0VarC.f.K(b0VarC.g).G(b0VarC.b).W()));
            }
        }
        return b0VarC;
    }

    public final d b() {
        d dVar = this.a;
        return !dVar.b ? dVar : new d(dVar.a, false);
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb = new StringBuilder(32);
        d dVar = this.a;
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            dVar.s(new x(temporalAccessor, this), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new DateTimeException(e.getMessage(), e);
        }
    }

    public <T> T parse(CharSequence charSequence, TemporalQuery<T> temporalQuery) {
        String string;
        Objects.requireNonNull(charSequence, "text");
        Objects.requireNonNull(temporalQuery, "query");
        try {
            return (T) a(charSequence).e(temporalQuery);
        } catch (DateTimeParseException e) {
            throw e;
        } catch (RuntimeException e2) {
            if (charSequence.length() > 64) {
                string = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                string = charSequence.toString();
            }
            DateTimeParseException dateTimeParseException = new DateTimeParseException("Text '" + string + "' could not be parsed: " + e2.getMessage(), e2);
            charSequence.toString();
            throw dateTimeParseException;
        }
    }

    public final String toString() {
        String string = this.a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }

    public DateTimeFormatter withDecimalStyle(DecimalStyle decimalStyle) {
        if (this.c.equals(decimalStyle)) {
            return this;
        }
        return new DateTimeFormatter(this.a, this.b, decimalStyle, this.d, this.e);
    }

    public DateTimeFormatter withLocale(Locale locale) {
        if (this.b.equals(locale)) {
            return this;
        }
        return new DateTimeFormatter(this.a, locale, this.c, this.d, this.e);
    }
}
