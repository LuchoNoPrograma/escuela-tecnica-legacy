import {createVuetify} from 'vuetify';
import '@/assets/scss/vuetify.scss';
import '@mdi/font/css/materialdesignicons.css';
import * as components from 'vuetify/components';
import {VDateInput} from 'vuetify/labs/VDateInput'

import * as directives from 'vuetify/directives';
import {es} from "vuetify/locale";
import {
    DefaultTheme,
    LightTheme1,
    LightTheme2,
    LightTheme3,
    LightTheme4,
    LightTheme5,
    LightTheme6,
    LightTheme7,
    LightTheme8
} from '@/theme/LightTheme';
import {
    DarkDefaultTheme,
    DarkTheme1,
    DarkTheme2,
    DarkTheme3,
    DarkTheme4,
    DarkTheme5,
    DarkTheme6,
    DarkTheme7,
    DarkTheme8
} from '@/theme/DarkTheme';

export default createVuetify({
    components: {
        ...components,
        VDateInput
    },
    directives,
    locale: {
        locale: 'es',
        fallback: 'es',
        messages: {es}
    },
    theme: {
        defaultTheme: 'DefaultTheme',
        themes: {
            DefaultTheme,
            LightTheme1,
            LightTheme2,
            LightTheme3,
            LightTheme4,
            LightTheme5,
            LightTheme6,
            LightTheme7,
            LightTheme8,
            DarkDefaultTheme,
            DarkTheme1,
            DarkTheme8,
            DarkTheme7,
            DarkTheme6,
            DarkTheme5,
            DarkTheme2,
            DarkTheme3,
            DarkTheme4
        }
    },
    defaults: {
        VAutocomplete: {
            color: 'primary',
            density: 'compact',
            variant: 'outlined',
            autoSelectFirst: true
        },
        VCard: {
            variant: 'elevated',
            rounded: 'md'
        },
        VChip:{
            variant: 'tonal',
            size: 'small',
        },
        VCheckbox: {
            color: 'primary',
            density: 'compact'
        },
        VDateInput: {
            variant: 'outlined',
            prependIcon: '',
            prependInnerIcon: '$calendar'
        },
        VDivider:{
            opacity: 1,
            color: 'primary'
        },
        VFileInput: {
            color: 'primary',
            density: 'compact',
            variant: 'outlined'
        },
        VInput: {
            density: 'compact'
        },
        VListItem: {
            minHeight: '38px'
        },
        VRadio: {
            color: 'primary',
            density: 'compact'
        },
        VSelect: {
            color: 'primary',
            density: 'compact',
            variant: 'outlined'
        },
        VTextField: {
            color: 'primary',
            density: 'compact',
            rounded: 'lg',
            variant: 'outlined',
            counter: true
        },
        VTextarea: {
            color: 'primary',
            density: 'compact',
            variant: 'outlined'
        },
        VTooltip: {
            location: 'top'
        }

    }
});
