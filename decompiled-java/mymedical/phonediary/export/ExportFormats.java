package com.mymedical.phonediary.export;

import androidx.core.view.MotionEventCompat;
import com.mymedical.phonediary.data.ContactEntity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: ExportFormats.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0016\u0010\u001a\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0016\u0010\u001f\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mymedical/phonediary/export/ExportFormats;", "", "<init>", "()V", "CRLF", "", "BOM", "VCARD_MAX_OCTETS", "", "FORMULA_STARTS", "", "build", "", "format", "Lcom/mymedical/phonediary/export/ExportFormat;", "contacts", "", "Lcom/mymedical/phonediary/data/ContactEntity;", "fileStamp", "now", "", "buildVcf", "escapeVcard", "value", "fold", "line", "buildCsv", "spreadsheetPhone", "phone", "protectFormula", "csvField", "buildText", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ExportFormats {
    private static final String BOM = "\ufeff";
    private static final String CRLF = "\r\n";
    private static final int VCARD_MAX_OCTETS = 75;
    public static final ExportFormats INSTANCE = new ExportFormats();
    private static final char[] FORMULA_STARTS = {'=', '+', '-', '@', '\t', '\r'};

    /* compiled from: ExportFormats.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportFormat.values().length];
            try {
                iArr[ExportFormat.VCF.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ExportFormat.CSV.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ExportFormat.TXT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ExportFormats() {
    }

    public final byte[] build(ExportFormat format, List<ContactEntity> contacts) {
        String text;
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        switch (WhenMappings.$EnumSwitchMapping$0[format.ordinal()]) {
            case 1:
                text = buildVcf(contacts);
                break;
            case 2:
                text = buildCsv(contacts);
                break;
            case 3:
                text = buildText(contacts);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final String fileStamp(long now) {
        String format = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date(now));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String buildVcf(List<ContactEntity> contacts) {
        StringBuilder out = new StringBuilder();
        for (ContactEntity contact : contacts) {
            String name = escapeVcard(contact.getDisplayName());
            out.append("BEGIN:VCARD").append(CRLF);
            out.append("VERSION:3.0").append(CRLF);
            out.append(fold("FN:" + name)).append(CRLF);
            out.append(fold("N:" + name + ";;;;")).append(CRLF);
            out.append("TEL;TYPE=CELL:").append(contact.getPhoneNumber()).append(CRLF);
            out.append("END:VCARD").append(CRLF);
        }
        String sb = out.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    private final String escapeVcard(String value) {
        StringBuilder sb = new StringBuilder();
        int length = value.length();
        for (int i = 0; i < length; i++) {
            char charAt = value.charAt(i);
            switch (charAt) {
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    Unit unit = Unit.INSTANCE;
                    break;
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    sb.append("\\,");
                    break;
                case ';':
                    sb.append("\\;");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                default:
                    sb.append(charAt);
                    break;
            }
        }
        return sb.toString();
    }

    private final String fold(String line) {
        int size;
        StringBuilder out = new StringBuilder();
        int bytes = 0;
        int i = 0;
        while (i < line.length()) {
            int codePoint = line.codePointAt(i);
            if (codePoint < 128) {
                size = 1;
            } else if (codePoint < 2048) {
                size = 2;
            } else {
                size = codePoint < 65536 ? 3 : 4;
            }
            if (bytes + size > VCARD_MAX_OCTETS) {
                out.append(CRLF).append(' ');
                bytes = 1;
            }
            out.appendCodePoint(codePoint);
            bytes += size;
            i += Character.charCount(codePoint);
        }
        String sb = out.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    private final String buildCsv(List<ContactEntity> contacts) {
        StringBuilder out = new StringBuilder(BOM);
        out.append("name,phone").append(CRLF);
        for (ContactEntity contact : contacts) {
            out.append(csvField(protectFormula(contact.getDisplayName()))).append(',').append(csvField(spreadsheetPhone(contact.getPhoneNumber()))).append(CRLF);
        }
        String sb = out.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    private final String spreadsheetPhone(String phone) {
        if (new Regex("^\\+91[0-9]{10}$").matches(phone)) {
            String substring = phone.substring(3, 8);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String substring2 = phone.substring(8);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            return "+91 " + substring + " " + substring2;
        }
        if (new Regex("^\\+[0-9]{7,15}$").matches(phone)) {
            String substring3 = phone.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
            return "+" + CollectionsKt.joinToString$default(StringsKt.chunked(substring3, 4), " ", null, null, 0, null, null, 62, null);
        }
        return phone;
    }

    private final String protectFormula(String value) {
        return ((value.length() > 0) && ArraysKt.contains(FORMULA_STARTS, value.charAt(0))) ? "'" + value : value;
    }

    private final String csvField(String value) {
        String str = value;
        boolean needsQuotes = false;
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                break;
            }
            char charAt = str.charAt(i);
            if (((charAt == ',' || charAt == '\"' || charAt == '\n' || charAt == '\r') ? (char) 1 : (char) 0) != 0) {
                needsQuotes = true;
                break;
            }
            i++;
        }
        if (needsQuotes) {
            return "\"" + StringsKt.replace$default(value, "\"", "\"\"", false, 4, (Object) null) + "\"";
        }
        return value;
    }

    private final String buildText(List<ContactEntity> contacts) {
        StringBuilder out = new StringBuilder();
        for (ContactEntity contact : contacts) {
            out.append(contact.getDisplayName()).append(": ").append(contact.getPhoneNumber()).append('\n');
        }
        String sb = out.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }
}
