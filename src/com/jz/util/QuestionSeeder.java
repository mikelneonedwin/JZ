package com.jz.util;

import com.jz.db.Database;

public class QuestionSeeder {

    static class QuestionModel {

        String question;
        String[] options;
        String answer;
        String category;

        QuestionModel(String question, String[] options, String answer, String category) {
            this.question = question;
            this.options = options;
            this.answer = answer;
            this.category = category;
        }
    }

    public static void main(String[] args) {
        QuestionModel[] questions = new QuestionModel[]{
            new QuestionModel(
            "What does 'Bash' stand for?",
            new String[]{"Bourne Again Shell", "Bash Shell", "Basic Shell", "Bash Script"},
            "Bourne Again Shell",
            "Bash"
            ),
            new QuestionModel(
            "Which command is used to display the current working directory in Bash?",
            new String[]{"pwd", "cd", "ls", "dir"},
            "pwd",
            "Bash"
            ),
            new QuestionModel(
            "What is the primary use of the 'echo' command in Bash?",
            new String[]{"Print environment variables", "Display the current date and time", "Output text to the terminal", "List files in a directory"},
            "Output text to the terminal",
            "Bash"
            ),
            new QuestionModel(
            "How do you comment a single line in a Bash script?",
            new String[]{"//", "#", "/* */", "--"},
            "#",
            "Bash"
            ),
            new QuestionModel(
            "Which operator is used for string concatenation in Bash?",
            new String[]{".", "+", "&", "||"},
            ".",
            "Bash"
            ),
            new QuestionModel(
            "How do you assign a value to a variable in Bash?",
            new String[]{"x = 5", "int x = 5", "x := 5", "x=5"},
            "x=5",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of the 'if' statement in Bash?",
            new String[]{"Define a loop", "Handle exceptions", "Perform conditional execution", "Create a function"},
            "Perform conditional execution",
            "Bash"
            ),
            new QuestionModel(
            "Which operator is used for numeric comparison in Bash?",
            new String[]{"==", "=", "!=", "<>"},
            "==",
            "Bash"
            ),
            new QuestionModel(
            "How do you read user input in a Bash script?",
            new String[]{"input()", "read", "gets", "stdin"},
            "read",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of the 'for' loop in Bash?",
            new String[]{"Iterate over an array", "Define a function", "Perform conditional execution", "Create a class"},
            "Iterate over an array",
            "Bash"
            ),
            new QuestionModel(
            "How do you define a function in Bash?",
            new String[]{"function", "def", "func", "fn"},
            "function",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash equivalent of 'null' in other programming languages?",
            new String[]{"None", "nil", "null", "undefined"},
            "null",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'break' in Bash loops?",
            new String[]{"Skip the current iteration", "End the loop", "Resume program execution", "Pause the loop"},
            "End the loop",
            "Bash"
            ),
            new QuestionModel(
            "Which operator is used for logical 'OR' in Bash?",
            new String[]{"&", "&&", "|", "||"},
            "||",
            "Bash"
            ),
            new QuestionModel(
            "How do you check the length of an array in Bash?",
            new String[]{"size", "length", "count", "${#array[@]}"},
            "${#array[@]}",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'case' in Bash?",
            new String[]{"Define a class", "Handle exceptions", "Perform pattern matching", "Create an array"},
            "Perform pattern matching",
            "Bash"
            ),
            new QuestionModel(
            "How do you define a constant in Bash?",
            new String[]{"const", "define_const", "constant", "readonly"},
            "readonly",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash convention for naming constants?",
            new String[]{"camelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "UPPERCASE",
            "Bash"
            ),
            new QuestionModel(
            "How do you redirect the standard output to a file in Bash?",
            new String[]{">", ">>", "<", ">&"},
            ">",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'elif' in Bash?",
            new String[]{"Define a function", "Handle exceptions", "Perform conditional execution", "Create a class"},
            "Perform conditional execution",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a file exists in Bash?",
            new String[]{"file_exists?", "exist_file?", "file_exist?", "test -e"},
            "test -e",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'continue' in Bash loops?",
            new String[]{"Skip the current iteration", "End the loop", "Resume program execution", "Pause the loop"},
            "Skip the current iteration",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a directory exists in Bash?",
            new String[]{"dir_exists?", "exist_dir?", "directory_exist?", "test -d"},
            "test -d",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'source' in Bash?",
            new String[]{"Include a file", "Extend script functionality", "Inherit from a superclass", "Import external libraries"},
            "Include a file",
            "Bash"
            ),
            new QuestionModel(
            "How do you perform arithmetic operations in Bash?",
            new String[]{"calc", "math", "$((expression))", "arith"},
            "$((expression))",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'while' in Bash?",
            new String[]{"Iterate over an array", "Define a function", "Perform conditional execution", "Create a class"},
            "Perform conditional execution",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a string is empty in Bash?",
            new String[]{"empty_string?", "string_empty?", "test -z", "is_empty()"},
            "test -z",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'unset' in Bash?",
            new String[]{"Delete a file", "Remove an environment variable", "Clear a directory", "Exit the script"},
            "Remove an environment variable",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a command was successful in Bash?",
            new String[]{"command_success?", "success_command?", "$?", "command_exit_code()"},
            "$?",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for the 'not equal' comparison?",
            new String[]{"!=", "==", "<>", "><"},
            "!=",
            "Bash"
            ),
            new QuestionModel(
            "How do you declare an array in Bash?",
            new String[]{"declare array", "array()", "array[]", "myArray=()"},
            "myArray=()",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'getopts' in Bash?",
            new String[]{"Parse command-line options", "Define a function", "Perform conditional execution", "Create a class"},
            "Parse command-line options",
            "Bash"
            ),
            new QuestionModel(
            "How do you declare an associative array in Bash?",
            new String[]{"declare associative_array", "associative_array()", "declare -A array", "array={}"},
            "declare -A array",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'export' in Bash?",
            new String[]{"Export data to a file", "Set environment variables", "Import external libraries", "Create a function"},
            "Set environment variables",
            "Bash"
            ),
            new QuestionModel(
            "How do you perform floating-point arithmetic in Bash?",
            new String[]{"float_calc", "bc", "math", "arith"},
            "bc",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'trap' in Bash?",
            new String[]{"Catch exceptions", "Handle signals", "Perform pattern matching", "Create a class"},
            "Handle signals",
            "Bash"
            ),
            new QuestionModel(
            "How do you compare strings in Bash for equality?",
            new String[]{"str_eq", "string_equal", "==", "="},
            "==",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'shift' in Bash?",
            new String[]{"Shift arguments in a function", "Create a new function", "Perform conditional execution", "Exit the script"},
            "Shift arguments in a function",
            "Bash"
            ),
            new QuestionModel(
            "How do you perform bitwise operations in Bash?",
            new String[]{"bitwise", "bitwise_ops", "&|", "(( ))"},
            "(( ))",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for logical 'AND'?",
            new String[]{"&", "&&", "|", "||"},
            "&&",
            "Bash"
            ),
            new QuestionModel(
            "How do you compare integers in Bash?",
            new String[]{"int_eq", "integer_equal", "-eq", "=="},
            "-eq",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'dirname' in Bash?",
            new String[]{"Get the directory name of a file", "Get the file name of a directory", "Move to the parent directory", "Create a new directory"},
            "Get the directory name of a file",
            "Bash"
            ),
            new QuestionModel(
            "How do you get the length of a string in Bash?",
            new String[]{"length_string", "string_length", "${#string}", "str_len()"},
            "${#string}",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash convention for naming variables?",
            new String[]{"CamelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "snake_case",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a file is executable in Bash?",
            new String[]{"file_executable?", "executable_file?", "test -x", "is_executable()"},
            "test -x",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'basename' in Bash?",
            new String[]{"Get the base name of a file", "Get the file name of a directory", "Move to the parent directory", "Create a new directory"},
            "Get the base name of a file",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a variable is set in Bash?",
            new String[]{"var_set?", "set_var?", "test -n", "is_set()"},
            "test -n",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for the 'less than' comparison?",
            new String[]{"<", "<=", ">", ">="},
            "<",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a file is a directory in Bash?",
            new String[]{"file_directory?", "directory_file?", "test -d", "is_directory()"},
            "test -d",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'type' in Bash?",
            new String[]{"Display the type of a command", "Define a function", "Perform conditional execution", "Create a class"},
            "Display the type of a command",
            "Bash"
            ),
            new QuestionModel(
            "How do you perform logical NOT in Bash?",
            new String[]{"not", "!", "not()", "logical_not()"},
            "!",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'eval' in Bash?",
            new String[]{"Evaluate a mathematical expression", "Define a function", "Perform conditional execution", "Create a class"},
            "Evaluate a mathematical expression",
            "Bash"
            ),
            new QuestionModel(
            "How do you compare integers in Bash for inequality?",
            new String[]{"int_neq", "integer_not_equal", "-ne", "!="},
            "-ne",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'getopts' in Bash?",
            new String[]{"Parse command-line options", "Define a function", "Perform conditional execution", "Create a class"},
            "Parse command-line options",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a file is readable in Bash?",
            new String[]{"file_readable?", "readable_file?", "test -r", "is_readable()"},
            "test -r",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'sleep' in Bash?",
            new String[]{"Sleep for a specified number of seconds", "Define a function", "Perform conditional execution", "Create a class"},
            "Sleep for a specified number of seconds",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a file is writable in Bash?",
            new String[]{"file_writable?", "writable_file?", "test -w", "is_writable()"},
            "test -w",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'shift' in Bash?",
            new String[]{"Shift arguments in a function", "Create a new function", "Perform conditional execution", "Exit the script"},
            "Shift arguments in a function",
            "Bash"
            ),
            new QuestionModel(
            "How do you perform command substitution in Bash?",
            new String[]{"command_substitution", "substitute", "$()", "sub()"},
            "$()",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for the 'greater than or equal to' comparison?",
            new String[]{">=", "<=", ">", "<"},
            ">=",
            "Bash"
            ),
            new QuestionModel(
            "How do you concatenate strings in Bash?",
            new String[]{"concatenate", "str_concat", "${str1}${str2}", "str_cat()"},
            "${str1}${str2}",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'history' in Bash?",
            new String[]{"Display command history", "Define a function", "Perform conditional execution", "Create a class"},
            "Display command history",
            "Bash"
            ),
            new QuestionModel(
            "How do you remove leading and trailing whitespace from a string in Bash?",
            new String[]{"trim", "strip", "ltrim_rtrim", "trim()"},
            "trim",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for the 'less than or equal to' comparison?",
            new String[]{"<=", ">=", "<", ">"},
            "<=",
            "Bash"
            ),
            new QuestionModel(
            "How do you split a string into an array in Bash?",
            new String[]{"split", "str_split", "IFS", "split()"},
            "IFS",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'pushd' in Bash?",
            new String[]{"Change the working directory", "Define a function", "Perform conditional execution", "Create a class"},
            "Change the working directory",
            "Bash"
            ),
            new QuestionModel(
            "How do you declare a global variable in Bash?",
            new String[]{"global_var", "declare -g", "global()", "var()"},
            "declare -g",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'popd' in Bash?",
            new String[]{"Return to the previous directory", "Define a function", "Perform conditional execution", "Create a class"},
            "Return to the previous directory",
            "Bash"
            ),
            new QuestionModel(
            "How do you convert a string to uppercase in Bash?",
            new String[]{"to_upper", "uppercase", "${string^^}", "toupper()"},
            "${string^^}",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'declare' in Bash?",
            new String[]{"Declare variables and set attributes", "Define a function", "Perform conditional execution", "Create a class"},
            "Declare variables and set attributes",
            "Bash"
            ),
            new QuestionModel(
            "How do you convert a string to lowercase in Bash?",
            new String[]{"to_lower", "lowercase", "${string,,}", "tolower()"},
            "${string,,}",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for file existence check?",
            new String[]{"file_exists?", "exist_file?", "test -e", "is_file_exists()"},
            "test -e",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a process is running in Bash?",
            new String[]{"process_running?", "running_process?", "ps", "is_process_running()"},
            "ps",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'kill' in Bash?",
            new String[]{"Terminate a process", "Define a function", "Perform conditional execution", "Create a class"},
            "Terminate a process",
            "Bash"
            ),
            new QuestionModel(
            "How do you check if a port is open in Bash?",
            new String[]{"port_open?", "open_port?", "netstat", "is_port_open()"},
            "netstat",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for numeric comparison?",
            new String[]{"==", "=", "!=", "<>"},
            "==",
            "Bash"
            ),
            new QuestionModel(
            "How do you calculate the length of an array in Bash?",
            new String[]{"array_length", "count_elements", "${#array[@]}", "array_len()"},
            "${#array[@]}",
            "Bash"
            ),
            new QuestionModel(
            "What is the purpose of 'wait' in Bash?",
            new String[]{"Wait for a process to finish", "Define a function", "Perform conditional execution", "Create a class"},
            "Wait for a process to finish",
            "Bash"
            ),
            new QuestionModel(
            "How do you append to a file in Bash?",
            new String[]{"append_file", ">>", "<", "append()"},
            ">>",
            "Bash"
            ),
            new QuestionModel(
            "What is the Bash operator for string comparison (less than or equal to)?",
            new String[]{"-le", "-ge", "-lt", "-gt"},
            "-le",
            "Bash"
            ),
            new QuestionModel(
            "How do you remove a file in Bash?",
            new String[]{"remove_file", "delete_file", "rm", "file_rm()"},
            "rm",
            "Bash"
            ),
            new QuestionModel(
            "What does CSS stand for?",
            new String[]{"Cascading Style Sheets", "Computer Style Sheets", "Creative Style Sheets", "Colorful Style Sheets"},
            "Cascading Style Sheets",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the background color of an element?",
            new String[]{"color", "background-color", "text-color", "bgcolor"},
            "background-color",
            "CSS"
            ),
            new QuestionModel(
            "What does the 'float' property in CSS do?",
            new String[]{"Makes text float in water", "Moves an element to the right", "Allows elements to wrap around an element", "Changes the font style"},
            "Allows elements to wrap around an element",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add space between the borders and content of an element?",
            new String[]{"padding", "margin", "border-spacing", "spacing"},
            "padding",
            "CSS"
            ),
            new QuestionModel(
            "In CSS, what does 'RGB' stand for?",
            new String[]{"Red, Green, Blue", "Really Good Buttons", "Radical Gradient Background", "Random Generated Border"},
            "Red, Green, Blue",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS selector is used to select elements with a specific class?",
            new String[]{".class", "#id", "element", "name"},
            ".class",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'media queries' in CSS?",
            new String[]{"To create animations", "To print documents", "To apply styles based on device characteristics", "To select fonts"},
            "To apply styles based on device characteristics",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to make text italic?",
            new String[]{"font-style", "text-style", "italic", "font-italic"},
            "font-style",
            "CSS"
            ),
            new QuestionModel(
            "What does the 'box-sizing' property in CSS control?",
            new String[]{"The size of the HTML box", "The size of the margin", "The size of the content box", "The size of the border"},
            "The size of the content box",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to set the font size of an element?",
            new String[]{"font-size", "text-size", "size", "font-style"},
            "font-size",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'z-index' in CSS?",
            new String[]{"To control the opacity of an element", "To specify the stacking order of elements", "To control the width of an element", "To create gradients"},
            "To specify the stacking order of elements",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add a shadow to an element's text?",
            new String[]{"text-shadow", "box-shadow", "element-shadow", "font-shadow"},
            "text-shadow",
            "CSS"
            ),
            new QuestionModel(
            "In CSS, what does the 'em' unit of measurement represent?",
            new String[]{"A relative unit based on the font size of the element", "A fixed unit of measurement", "An absolute unit of measurement", "A unit of measurement based on the viewport width"},
            "A relative unit based on the font size of the element",
            "CSS"
            ),
            new QuestionModel(
            "What does 'CSS specificity' refer to?",
            new String[]{"The importance of a stylesheet", "The order in which styles are applied", "The way styles are written", "The hierarchy of selector importance"},
            "The hierarchy of selector importance",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the color of text?",
            new String[]{"text-color", "font-color", "color", "text-style"},
            "color",
            "CSS"
            ),
            new QuestionModel(
            "What does 'RWD' stand for in the context of web design?",
            new String[]{"Responsive Web Design", "Really Wide Dimensions", "Remote Web Development", "Rapid Web Deployment"},
            "Responsive Web Design",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'pseudo-classes' in CSS?",
            new String[]{"To select elements with specific class names", "To apply styles to elements based on their state or position", "To create animations", "To group elements"},
            "To apply styles to elements based on their state or position",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add a background image to an element?",
            new String[]{"background-image", "image", "background", "image-source"},
            "background-image",
            "CSS"
            ),
            new QuestionModel(
            "What is 'CSS grid' used for?",
            new String[]{"To create responsive images", "To structure and align elements in a grid layout", "To create animations", "To change font styles"},
            "To structure and align elements in a grid layout",
            "CSS"
            ),
            new QuestionModel(
            "What does the 'display' property in CSS control?",
            new String[]{"The width of an element", "The visibility of an element", "How an element is displayed in the layout", "The color of an element"},
            "How an element is displayed in the layout",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the width of an element's border?",
            new String[]{"border-width", "border-size", "border", "width"},
            "border-width",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'transitions' in CSS?",
            new String[]{"To create responsive designs", "To apply styles to links", "To add smooth animations to property changes", "To control the page layout"},
            "To add smooth animations to property changes",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the style of an element's border?",
            new String[]{"border-style", "border", "style", "border-design"},
            "border-style",
            "CSS"
            ),
            new QuestionModel(
            "In CSS, what does 'RWD' stand for?",
            new String[]{"Responsive Web Design", "Really Wide Dimensions", "Remote Web Development", "Rapid Web Deployment"},
            "Responsive Web Design",
            "CSS"
            ),
            new QuestionModel(
            "What does 'CSS specificity' refer to?",
            new String[]{"The importance of a stylesheet", "The order in which styles are applied", "The way styles are written", "The hierarchy of selector importance"},
            "The hierarchy of selector importance",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the color of text?",
            new String[]{"text-color", "font-color", "color", "text-style"},
            "color",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'pseudo-classes' in CSS?",
            new String[]{"To select elements with specific class names", "To apply styles to elements based on their state or position", "To create animations", "To group elements"},
            "To apply styles to elements based on their state or position",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add a background image to an element?",
            new String[]{"background-image", "image", "background", "image-source"},
            "background-image",
            "CSS"
            ),
            new QuestionModel(
            "What is 'CSS grid' used for?",
            new String[]{"To create responsive images", "To structure and align elements in a grid layout", "To create animations", "To change font styles"},
            "To structure and align elements in a grid layout",
            "CSS"
            ),
            new QuestionModel(
            "What does the 'display' property in CSS control?",
            new String[]{"The width of an element", "The visibility of an element", "How an element is displayed in the layout", "The color of an element"},
            "How an element is displayed in the layout",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the width of an element's border?",
            new String[]{"border-width", "border-size", "border", "width"},
            "border-width",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'transitions' in CSS?",
            new String[]{"To create responsive designs", "To apply styles to links", "To add smooth animations to property changes", "To control the page layout"},
            "To add smooth animations to property changes",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the style of an element's border?",
            new String[]{"border-style", "border", "style", "border-design"},
            "border-style",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'flexbox' in CSS?",
            new String[]{"To create animations", "To structure and align elements in a flexible layout", "To apply text styles", "To add gradients to elements"},
            "To structure and align elements in a flexible layout",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the font weight of text?",
            new String[]{"font-style", "font-weight", "text-weight", "weight"},
            "font-weight",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of the 'position' property in CSS?",
            new String[]{"To change the element's background color", "To specify how an element is positioned within its parent", "To add shadows to text", "To create responsive designs"},
            "To specify how an element is positioned within its parent",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to create a 3D effect on an element?",
            new String[]{"3d-effect", "transform", "perspective", "shadow"},
            "perspective",
            "CSS"
            ),
            new QuestionModel(
            "What does 'CSS preprocessors' like Sass and Less do?",
            new String[]{"They validate CSS code", "They minify CSS code", "They generate CSS code from higher-level syntax", "They add animations to CSS code"},
            "They generate CSS code from higher-level syntax",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the order of flex items in a flex container?",
            new String[]{"flex-order", "order", "item-order", "flex-item-order"},
            "order",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'pseudo-elements' in CSS?",
            new String[]{"To select elements with specific class names", "To apply styles to elements based on their state or position", "To create animations", "To style a specific part of an element"},
            "To style a specific part of an element",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add a border to an element?",
            new String[]{"border", "border-color", "add-border", "element-border"},
            "border",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'CSS variables' (custom properties) in CSS?",
            new String[]{"To store JavaScript functions", "To store key-value pairs for use in CSS", "To create animations", "To change the structure of the HTML document"},
            "To store key-value pairs for use in CSS",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the size of an element's text?",
            new String[]{"font-size", "text-size", "size", "font-style"},
            "font-size",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'CSS animations'?",
            new String[]{"To create responsive designs", "To add interactivity to web pages", "To create smooth transitions and visual effects", "To define HTML structure"},
            "To create smooth transitions and visual effects",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the font family of text?",
            new String[]{"font-family", "text-family", "family", "font-style"},
            "font-family",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'CSS frameworks' like Bootstrap?",
            new String[]{"To validate CSS code", "To generate CSS code from higher-level syntax", "To provide pre-designed styles and layout components", "To add animations to CSS code"},
            "To provide pre-designed styles and layout components",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the spacing between lines of text?",
            new String[]{"line-height", "spacing", "text-spacing", "line-style"},
            "line-height",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'vendor prefixes' in CSS?",
            new String[]{"To specify the vendor of the CSS file", "To add animations to CSS code", "To ensure compatibility with different browsers", "To create responsive designs"},
            "To ensure compatibility with different browsers",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the transparency of an element?",
            new String[]{"transparency", "opacity", "visible", "background-opacity"},
            "opacity",
            "CSS"
            ),
            new QuestionModel(
            "What does 'CSS specificity' refer to?",
            new String[]{"The importance of a stylesheet", "The order in which styles are applied", "The way styles are written", "The hierarchy of selector importance"},
            "The hierarchy of selector importance",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the color of text?",
            new String[]{"text-color", "font-color", "color", "text-style"},
            "color",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'pseudo-classes' in CSS?",
            new String[]{"To select elements with specific class names", "To apply styles to elements based on their state or position", "To create animations", "To group elements"},
            "To apply styles to elements based on their state or position",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add a background image to an element?",
            new String[]{"background-image", "image", "background", "image-source"},
            "background-image",
            "CSS"
            ),
            new QuestionModel(
            "What is 'CSS grid' used for?",
            new String[]{"To create responsive images", "To structure and align elements in a grid layout", "To create animations", "To change font styles"},
            "To structure and align elements in a grid layout",
            "CSS"
            ),
            new QuestionModel(
            "What does the 'display' property in CSS control?",
            new String[]{"The width of an element", "The visibility of an element", "How an element is displayed in the layout", "The color of an element"},
            "How an element is displayed in the layout",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the width of an element's border?",
            new String[]{"border-width", "border-size", "border", "width"},
            "border-width",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'transitions' in CSS?",
            new String[]{"To create responsive designs", "To apply styles to links", "To add smooth animations to property changes", "To control the page layout"},
            "To add smooth animations to property changes",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the style of an element's border?",
            new String[]{"border-style", "border", "style", "border-design"},
            "border-style",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'flexbox' in CSS?",
            new String[]{"To create animations", "To structure and align elements in a flexible layout", "To apply text styles", "To add gradients to elements"},
            "To structure and align elements in a flexible layout",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the font weight of text?",
            new String[]{"font-style", "font-weight", "text-weight", "weight"},
            "font-weight",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of the 'position' property in CSS?",
            new String[]{"To change the element's background color", "To specify how an element is positioned within its parent", "To add shadows to text", "To create responsive designs"},
            "To specify how an element is positioned within its parent",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to create a 3D effect on an element?",
            new String[]{"3d-effect", "transform", "perspective", "shadow"},
            "perspective",
            "CSS"
            ),
            new QuestionModel(
            "What does 'CSS preprocessors' like Sass and Less do?",
            new String[]{"They validate CSS code", "They minify CSS code", "They generate CSS code from higher-level syntax", "They add animations to CSS code"},
            "They generate CSS code from higher-level syntax",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the order of flex items in a flex container?",
            new String[]{"flex-order", "order", "item-order", "flex-item-order"},
            "order",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'pseudo-elements' in CSS?",
            new String[]{"To select elements with specific class names", "To apply styles to elements based on their state or position", "To create animations", "To style a specific part of an element"},
            "To style a specific part of an element",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to add a border to an element?",
            new String[]{"border", "border-color", "add-border", "element-border"},
            "border",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'CSS variables' (custom properties) in CSS?",
            new String[]{"To store JavaScript functions", "To store key-value pairs for use in CSS", "To create animations", "To change the structure of the HTML document"},
            "To store key-value pairs for use in CSS",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the size of an element's text?",
            new String[]{"font-size", "text-size", "size", "font-style"},
            "font-size",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'CSS animations'?",
            new String[]{"To create responsive designs", "To add interactivity to web pages", "To create smooth transitions and visual effects", "To define HTML structure"},
            "To create smooth transitions and visual effects",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the font family of text?",
            new String[]{"font-family", "text-family", "family", "font-style"},
            "font-family",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'CSS frameworks' like Bootstrap?",
            new String[]{"To validate CSS code", "To generate CSS code from higher-level syntax", "To provide pre-designed styles and layout components", "To add animations to CSS code"},
            "To provide pre-designed styles and layout components",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the spacing between lines of text?",
            new String[]{"line-height", "spacing", "text-spacing", "line-style"},
            "line-height",
            "CSS"
            ),
            new QuestionModel(
            "What is the purpose of 'vendor prefixes' in CSS?",
            new String[]{"To specify the vendor of the CSS file", "To add animations to CSS code", "To ensure compatibility with different browsers", "To create responsive designs"},
            "To ensure compatibility with different browsers",
            "CSS"
            ),
            new QuestionModel(
            "Which CSS property is used to change the transparency of an element?",
            new String[]{"transparency", "opacity", "visible", "background-opacity"},
            "opacity",
            "CSS"
            ),
            new QuestionModel(
            "What is the primary use of Dart?",
            new String[]{"Web development", "Data analysis", "Game development", "Mobile app development"},
            "Mobile app development",
            "Dart"
            ),
            new QuestionModel(
            "Which tool is used to compile Dart code into JavaScript?",
            new String[]{"dart2js", "DartScript", "DartCompile", "Dart2JsCompiler"},
            "dart2js",
            "Dart"
            ),
            new QuestionModel(
            "What is the extension for Dart source files?",
            new String[]{".dart", ".d", ".src", ".code"},
            ".dart",
            "Dart"
            ),
            new QuestionModel(
            "Which keyword is used to define a variable in Dart?",
            new String[]{"var", "int", "let", "define"},
            "var",
            "Dart"
            ),
            new QuestionModel(
            "How do you print output to the console in Dart?",
            new String[]{"console.log", "print", "write", "output"},
            "print",
            "Dart"
            ),
            new QuestionModel(
            "What is the entry point for a Dart application?",
            new String[]{"main.dart", "index.html", "app.js", "start.dart"},
            "main.dart",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a function in Dart?",
            new String[]{"function", "func", "def", "void"},
            "void",
            "Dart"
            ),
            new QuestionModel(
            "Which data type represents a sequence of characters in Dart?",
            new String[]{"int", "float", "string", "array"},
            "string",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart equivalent of null in other languages?",
            new String[]{"None", "nil", "null", "undefined"},
            "null",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a constant in Dart?",
            new String[]{"const", "define_const", "constant", "Const"},
            "const",
            "Dart"
            ),
            new QuestionModel(
            "Which keyword is used to create a new instance of a class in Dart?",
            new String[]{"new", "create", "instance", "instantiate"},
            "new",
            "Dart"
            ),
            new QuestionModel(
            "What does 'async' and 'await' do in Dart?",
            new String[]{"Define a class", "Handle exceptions", "Perform asynchronous operations", "Create an array"},
            "Perform asynchronous operations",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a class in Dart?",
            new String[]{"define class", "classdef", "class", "new class"},
            "class",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of the 'super' keyword in Dart?",
            new String[]{"Reference the superclass", "Define a subclass", "Stop program execution", "Create a superclass"},
            "Reference the superclass",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart operator for string concatenation?",
            new String[]{"+", "&", "||", "concat"},
            "+",
            "Dart"
            ),
            new QuestionModel(
            "How do you define an if statement in Dart?",
            new String[]{"if", "condition", "check", "when"},
            "if",
            "Dart"
            ),
            new QuestionModel(
            "What is the scope of a local variable in Dart?",
            new String[]{"Global", "Class", "Instance", "Function"},
            "Function",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart operator for the 'equals' comparison?",
            new String[]{"==", "=", "===", "eq"},
            "==",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a list (array) in Dart?",
            new String[]{"create_list", "list", "List()", "Array()"},
            "List()",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'is' in Dart?",
            new String[]{"Check if an object is of a certain type", "Create a new instance", "Define a constant", "Reference a superclass"},
            "Check if an object is of a certain type",
            "Dart"
            ),
            new QuestionModel(
            "How do you check the length of a list in Dart?",
            new String[]{"size", "length", "count", "elements"},
            "length",
            "Dart"
            ),
            new QuestionModel(
            "What is the keyword for defining a switch case in Dart?",
            new String[]{"if", "case", "switch", "when"},
            "case",
            "Dart"
            ),
            new QuestionModel(
            "Which data type represents a list of key-value pairs in Dart?",
            new String[]{"int", "float", "string", "map"},
            "map",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart convention for naming constants?",
            new String[]{"camelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "UPPERCASE",
            "Dart"
            ),
            new QuestionModel(
            "What is a 'null-aware operator' in Dart?",
            new String[]{"Operator that handles null values", "Operator that is always null", "Operator for logical operations", "Operator for bitwise operations"},
            "Operator that handles null values",
            "Dart"
            ),
            new QuestionModel(
            "How do you import external libraries in Dart?",
            new String[]{"import", "require", "include", "load"},
            "import",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart operator for logical 'OR'?",
            new String[]{"&", "&&", "|", "||"},
            "||",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart convention for naming variables?",
            new String[]{"CamelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "camelCase",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a range of values in Dart?",
            new String[]{"range", "..", "to", "..="},
            "..",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'sort' in Dart?",
            new String[]{"Sort a list", "Create a new list", "Shuffle a list", "Reverse a list"},
            "Sort a list",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart keyword for defining a default case in a switch statement?",
            new String[]{"default", "else", "case", "when"},
            "default",
            "Dart"
            ),
            new QuestionModel(
            "How do you define an anonymous function in Dart?",
            new String[]{"function", "func", "lambda", "() =>"},
            "() =>",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'async' in Dart function declarations?",
            new String[]{"Define a class", "Indicate asynchronous functions", "Perform pattern matching", "Create an array"},
            "Indicate asynchronous functions",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a set in Dart?",
            new String[]{"create_set", "set", "Set()", "HashSet()"},
            "Set()",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'switch' in Dart?",
            new String[]{"Define a class", "Handle exceptions", "Perform pattern matching", "Create an array"},
            "Perform pattern matching",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart convention for naming functions?",
            new String[]{"CamelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "camelCase",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a map (dictionary) in Dart?",
            new String[]{"create_map", "map", "Map()", "HashMap()"},
            "Map()",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'yield' in Dart?",
            new String[]{"Stop program execution", "Output a value", "Call a block", "Create a coroutine"},
            "Output a value",
            "Dart"
            ),
            new QuestionModel(
            "How do you convert a string to an integer in Dart?",
            new String[]{"string.to_int", "int(string)", "string_to_integer(string)", "int.parse(string)"},
            "int.parse(string)",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'yield' in Dart with a generator function?",
            new String[]{"Stop program execution", "Output a value", "Call a block", "Create a coroutine"},
            "Create a coroutine",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a symbol in Dart?",
            new String[]{":symbol", "'symbol'", "Symbol()", ":Symbol()"},
            ":symbol",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'replace' in Dart?",
            new String[]{"Replace text in a string", "Substring extraction", "Concatenate two strings", "Convert to uppercase"},
            "Replace text in a string",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a range in Dart with exclusive end?",
            new String[]{"..", "...", "to", "..="},
            "...",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'join' in Dart?",
            new String[]{"Join list elements into a string", "Sort a list", "Shuffle a list", "Reverse a list"},
            "Join list elements into a string",
            "Dart"
            ),
            new QuestionModel(
            "How do you check if a list contains a specific element in Dart?",
            new String[]{"contains", "includes", "has", "check"},
            "contains",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'catch' in Dart exception handling?",
            new String[]{"Throw an exception", "Handle exceptions", "Define a block", "Stop program execution"},
            "Handle exceptions",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a lambda (anonymous function) in Dart?",
            new String[]{"define_lambda", "create_lambda", "lambda", "() =>"},
            "() =>",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'forEach' in Dart?",
            new String[]{"Iterate over a list", "Sort a list", "Shuffle a list", "Reverse a list"},
            "Iterate over a list",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a switch case with multiple values in Dart?",
            new String[]{"case 1, 2:", "case [1, 2]:", "case (1, 2):", "case {1, 2}:"},
            "case 1, 2:",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'on' in Dart catch clauses?",
            new String[]{"Specify the exception type", "Catch all exceptions", "Define a block", "Stop program execution"},
            "Specify the exception type",
            "Dart"
            ),
            new QuestionModel(
            "How do you convert a string to lowercase in Dart?",
            new String[]{"to_lower", "lowercase", "string.toLowerCase()", "toLowerCase()"},
            "toLowerCase()",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'rethrow' in Dart?",
            new String[]{"Throw a new exception", "Rethrow the current exception", "Handle exceptions", "Stop program execution"},
            "Rethrow the current exception",
            "Dart"
            ),
            new QuestionModel(
            "How do you read from a file in Dart?",
            new String[]{"read_file", "File.read", "File.readSync", "IO.open"},
            "File.read",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'finally' in Dart exception handling?",
            new String[]{"Stop program execution", "Always execute code", "Handle exceptions", "Define a block"},
            "Always execute code",
            "Dart"
            ),
            new QuestionModel(
            "How do you throw a custom exception in Dart?",
            new String[]{"throw", "raise", "exception", "error"},
            "throw",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'try' in Dart exception handling?",
            new String[]{"Throw an exception", "Handle exceptions", "Define a block", "Stop program execution"},
            "Handle exceptions",
            "Dart"
            ),
            new QuestionModel(
            "How do you define an enum in Dart?",
            new String[]{"enum", "define_enum", "create_enum", "Enum()"},
            "enum",
            "Dart"
            ),
            new QuestionModel(
            "What is the Dart operator for the 'not equal' comparison?",
            new String[]{"!=", "==", "<>", "><"},
            "!=",
            "Dart"
            ),
            new QuestionModel(
            "How do you define a stream in Dart?",
            new String[]{"stream", "define_stream", "create_stream", "Stream()"},
            "Stream()",
            "Dart"
            ),
            new QuestionModel(
            "What is the purpose of 'async*' in Dart?",
            new String[]{"Define a class", "Handle exceptions", "Perform asynchronous operations", "Create an asynchronous generator"},
            "Create an asynchronous generator",
            "Dart"
            ),
            new QuestionModel(
            "How do you convert a string to uppercase in Dart?",
            new String[]{"to_upper", "uppercase", "string.toUpperCase()", "toUpperCase()"},
            "toUpperCase()",
            "Dart"
            ),
            new QuestionModel(
            "What is Java?",
            new String[]{"A high-level programming language", "A database management system", "A text editor", "A markup language"},
            "A high-level programming language",
            "Java"
            ),
            new QuestionModel(
            "Which programming paradigm does Java primarily support?",
            new String[]{"Object-oriented", "Procedural", "Functional", "Imperative"},
            "Object-oriented",
            "Java"
            ),
            new QuestionModel(
            "What is the Java 'main' method used for?",
            new String[]{"Entry point for Java applications", "Defining classes", "Creating GUIs", "Database queries"},
            "Entry point for Java applications",
            "Java"
            ),
            new QuestionModel(
            "How do you define a class in Java?",
            new String[]{"Using the 'class' keyword", "Using the 'type' keyword", "Using the 'define' keyword", "Using the 'function' keyword"},
            "Using the 'class' keyword",
            "Java"
            ),
            new QuestionModel(
            "What is a 'variable' in Java?",
            new String[]{"A named container for data", "A conditional statement", "A loop", "A database table"},
            "A named container for data",
            "Java"
            ),
            new QuestionModel(
            "What is Java's 'System.out.println()' used for?",
            new String[]{"To print output to the console", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To print output to the console",
            "Java"
            ),
            new QuestionModel(
            "What is 'if...else' used for in Java?",
            new String[]{"Conditional execution of code", "Defining classes", "Creating loops", "Styling web pages"},
            "Conditional execution of code",
            "Java"
            ),
            new QuestionModel(
            "What is a 'for' loop used for in Java?",
            new String[]{"Iterating over a sequence of items", "Defining classes", "Creating conditions", "Manipulating databases"},
            "Iterating over a sequence of items",
            "Java"
            ),
            new QuestionModel(
            "How do you declare a method in Java?",
            new String[]{"Using the 'void' keyword", "Using the 'method' keyword", "Using the 'declare' keyword", "Using the 'function' keyword"},
            "Using the 'void' keyword",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java Virtual Machine (JVM)'?",
            new String[]{"An execution environment for Java bytecode", "A database management system", "A web framework", "A markup language"},
            "An execution environment for Java bytecode",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java SE'?",
            new String[]{"Java Standard Edition", "Java Script Edition", "Java Special Edition", "Java Server Edition"},
            "Java Standard Edition",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java EE'?",
            new String[]{"Java Enterprise Edition", "Java Script Edition", "Java Special Edition", "Java Server Edition"},
            "Java Enterprise Edition",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java ME'?",
            new String[]{"Java Micro Edition", "Java Script Edition", "Java Special Edition", "Java Server Edition"},
            "Java Micro Edition",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaFX'?",
            new String[]{"A Java-based framework for building rich client applications", "A text editor", "A database management system", "A markup language"},
            "A Java-based framework for building rich client applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'JAR' in Java?",
            new String[]{"Java Archive", "Java Resource", "Java Repository", "Java Runtime"},
            "Java Archive",
            "Java"
            ),
            new QuestionModel(
            "What is 'JRE' in Java?",
            new String[]{"Java Runtime Environment", "Java Resource Editor", "Java Repository Environment", "Java Runtime Edition"},
            "Java Runtime Environment",
            "Java"
            ),
            new QuestionModel(
            "What is 'JDK' in Java?",
            new String[]{"Java Development Kit", "Java Database Kit", "Java Documentation Kit", "Java Deployment Kit"},
            "Java Development Kit",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaBeans'?",
            new String[]{"Reusable software components", "A database management system", "A web framework", "A markup language"},
            "Reusable software components",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java Servlet'?",
            new String[]{"A Java-based web component", "A database management system", "A text editor", "A markup language"},
            "A Java-based web component",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaServer Pages (JSP)'?",
            new String[]{"A technology for building dynamic web pages", "A database management system", "A text editor", "A markup language"},
            "A technology for building dynamic web pages",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java Applet'?",
            new String[]{"A small application that runs within a web browser", "A database management system", "A text editor", "A markup language"},
            "A small application that runs within a web browser",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaFX Script'?",
            new String[]{"A scripting language for building JavaFX applications", "A database management system", "A text editor", "A markup language"},
            "A scripting language for building JavaFX applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'Garbage Collection' in Java?",
            new String[]{"Automatic memory management", "A database management system", "A web framework", "A markup language"},
            "Automatic memory management",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java SecurityManager' used for?",
            new String[]{"To control access to resources", "A database management system", "A text editor", "A markup language"},
            "To control access to resources",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java Native Interface (JNI)'?",
            new String[]{"A programming framework for integrating Java with native code", "A database management system", "A web framework", "A markup language"},
            "A programming framework for integrating Java with native code",
            "Java"
            ),
            new QuestionModel(
            "What is 'Eclipse' in the context of Java?",
            new String[]{"An integrated development environment (IDE)", "A database management system", "A text editor", "A markup language"},
            "An integrated development environment (IDE)",
            "Java"
            ),
            new QuestionModel(
            "What is 'NetBeans' in the context of Java?",
            new String[]{"An integrated development environment (IDE)", "A database management system", "A web framework", "A markup language"},
            "An integrated development environment (IDE)",
            "Java"
            ),
            new QuestionModel(
            "What is 'Maven' used for in Java?",
            new String[]{"A build automation tool", "A database management system", "A web framework", "A markup language"},
            "A build automation tool",
            "Java"
            ),
            new QuestionModel(
            "What is 'Gradle' used for in Java?",
            new String[]{"A build automation tool", "A database management system", "A web framework", "A markup language"},
            "A build automation tool",
            "Java"
            ),
            new QuestionModel(
            "What is 'Spring Framework' in Java?",
            new String[]{"A comprehensive and modular framework for building enterprise applications", "A database management system", "A web framework", "A markup language"},
            "A comprehensive and modular framework for building enterprise applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'Hibernate' used for in Java?",
            new String[]{"An object-relational mapping (ORM) framework", "A database management system", "A web framework", "A markup language"},
            "An object-relational mapping (ORM) framework",
            "Java"
            ),
            new QuestionModel(
            "What is 'JUnit' used for in Java?",
            new String[]{"A testing framework", "A database management system", "A web framework", "A markup language"},
            "A testing framework",
            "Java"
            ),
            new QuestionModel(
            "What is 'Log4j' used for in Java?",
            new String[]{"A logging framework", "A database management system", "A web framework", "A markup language"},
            "A logging framework",
            "Java"
            ),
            new QuestionModel(
            "What is 'JDBC' in Java?",
            new String[]{"Java Database Connectivity", "A database management system", "A web framework", "A markup language"},
            "Java Database Connectivity",
            "Java"
            ),
            new QuestionModel(
            "What is 'Swing' in Java?",
            new String[]{"A GUI toolkit", "A database management system", "A web framework", "A markup language"},
            "A GUI toolkit",
            "Java"
            ),
            new QuestionModel(
            "What is 'AWT' in Java?",
            new String[]{"Abstract Window Toolkit", "A database management system", "A web framework", "A markup language"},
            "Abstract Window Toolkit",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaFX CSS' used for?",
            new String[]{"Styling JavaFX applications", "A database management system", "A web framework", "A markup language"},
            "Styling JavaFX applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaFX Scene Builder'?",
            new String[]{"A visual layout tool for JavaFX applications", "A database management system", "A web framework", "A markup language"},
            "A visual layout tool for JavaFX applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'SwingWorker' in Java used for?",
            new String[]{"A concurrent utility for Swing applications", "A database management system", "A web framework", "A markup language"},
            "A concurrent utility for Swing applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'Java Naming and Directory Interface (JNDI)' used for?",
            new String[]{"Accessing directory services", "A database management system", "A web framework", "A markup language"},
            "Accessing directory services",
            "Java"
            ),
            new QuestionModel(
            "What is 'JPA' in Java?",
            new String[]{"Java Persistence API", "A database management system", "A web framework", "A markup language"},
            "Java Persistence API",
            "Java"
            ),
            new QuestionModel(
            "What is 'JavaFX WebView'?",
            new String[]{"A component for embedding web content in JavaFX applications", "A database management system", "A web framework", "A markup language"},
            "A component for embedding web content in JavaFX applications",
            "Java"
            ),
            new QuestionModel(
            "What is 'Jakarta EE'?",
            new String[]{"A set of specifications for enterprise Java", "A database management system", "A web framework", "A markup language"},
            "A set of specifications for enterprise Java",
            "Java"
            ),
            new QuestionModel(
            "What is 'Tomcat' in Java?",
            new String[]{"An open-source web server and servlet container", "A database management system", "A web framework", "A markup language"},
            "An open-source web server and servlet container",
            "Java"
            ),
            new QuestionModel(
            "What does JSON stand for?",
            new String[]{"JavaScript Object Notation", "JavaScript Object Navigation", "JavaScript Order of Numbers", "JavaScript Object Naming"},
            "JavaScript Object Notation",
            "JSON"
            ),
            new QuestionModel(
            "Which data types can be represented in JSON?",
            new String[]{"Strings, numbers, booleans, objects, arrays, and null", "Strings, numbers, and booleans only", "Objects and arrays only", "Strings, objects, and arrays only"},
            "Strings, numbers, booleans, objects, arrays, and null",
            "JSON"
            ),
            new QuestionModel(
            "What is the file extension commonly used for JSON files?",
            new String[]{".js", ".txt", ".json", ".data"},
            ".json",
            "JSON"
            ),
            new QuestionModel(
            "Which character is used to separate key-value pairs in a JSON object?",
            new String[]{":", ";", ",", "="},
            ":",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, which data type is represented by 'null'?",
            new String[]{"Empty string", "Undefined", "No value", "Zero"},
            "No value",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON.stringify() in JavaScript?",
            new String[]{"To convert a JSON object to a string", "To parse a JSON string into a JavaScript object", "To compare two JSON objects", "To check if a key exists in a JSON object"},
            "To convert a JSON object to a string",
            "JSON"
            ),
            new QuestionModel(
            "How is a JSON array different from a JSON object?",
            new String[]{"An array contains an ordered list of values, while an object contains key-value pairs", "An array contains key-value pairs, while an object contains an ordered list of values", "There is no difference, they are the same", "An array is always nested inside an object"},
            "An array contains an ordered list of values, while an object contains key-value pairs",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, what is the purpose of square brackets '[' and ']'?",
            new String[]{"To denote an object", "To denote an array", "To separate key-value pairs", "To denote a function"},
            "To denote an array",
            "JSON"
            ),
            new QuestionModel(
            "What is JSON parsing?",
            new String[]{"The process of converting a JSON string into a JavaScript object", "The process of converting a JavaScript object into a JSON string", "The process of deleting a key from a JSON object", "The process of finding the length of a JSON array"},
            "The process of converting a JSON string into a JavaScript object",
            "JSON"
            ),
            new QuestionModel(
            "What is the correct JSON syntax for an empty object?",
            new String[]{"{}", "[]", "null", "''"},
            "{}",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, can you use single quotes (') instead of double quotes (\") for strings?",
            new String[]{"Yes, both single and double quotes are allowed", "No, only double quotes are allowed for strings", "Yes, but only for object keys", "No, single quotes are not allowed at all"},
            "No, only double quotes are allowed for strings",
            "JSON"
            ),
            new QuestionModel(
            "Which JavaScript method is used to parse a JSON string into a JavaScript object?",
            new String[]{"JSON.parse()", "JSON.stringify()", "parseJSON()", "stringifyJSON()"},
            "JSON.parse()",
            "JSON"
            ),
            new QuestionModel(
            "What does the JSON data format primarily focus on?",
            new String[]{"Data interchange and ease of parsing", "Data visualization and graphics", "Data encryption and security", "Data sorting and searching"},
            "Data interchange and ease of parsing",
            "JSON"
            ),
            new QuestionModel(
            "Which character is used to separate elements in a JSON array?",
            new String[]{":", ";", ",", "="},
            ",",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON schema?",
            new String[]{"To define the structure and validation rules for JSON data", "To convert JSON data to XML format", "To encrypt JSON data for security", "To compress JSON data for storage"},
            "To define the structure and validation rules for JSON data",
            "JSON"
            ),
            new QuestionModel(
            "Which of the following is not a valid JSON data type?",
            new String[]{"String", "Number", "Function", "Boolean"},
            "Function",
            "JSON"
            ),
            new QuestionModel(
            "What is the difference between JSON and XML?",
            new String[]{"JSON uses less verbose syntax and is easier for machines to parse", "XML is primarily used for data interchange, while JSON is for markup", "JSON allows for richer data structures than XML", "There is no difference, they are interchangeable"},
            "JSON uses less verbose syntax and is easier for machines to parse",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'JSON.stringify()' method?",
            new String[]{"To parse a JSON string into a JavaScript object", "To validate the structure of a JSON object", "To convert a JavaScript object into a JSON string", "To create a new JSON object"},
            "To convert a JavaScript object into a JSON string",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, what is the purpose of the 'true' value?",
            new String[]{"To represent a true statement", "To indicate the start of a JSON object", "To represent the boolean value 'true'", "To denote the end of a JSON array"},
            "To represent the boolean value 'true'",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'JSON.parse()' method?",
            new String[]{"To convert a JSON string into a JavaScript object", "To convert a JavaScript object into a JSON string", "To stringify a JSON object", "To check if a JSON object is empty"},
            "To convert a JSON string into a JavaScript object",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, what is the purpose of the 'false' value?",
            new String[]{"To represent a false statement", "To indicate the start of a JSON object", "To represent the boolean value 'false'", "To denote the end of a JSON array"},
            "To represent the boolean value 'false'",
            "JSON"
            ),
            new QuestionModel(
            "What is JSONP (JSON with Padding)?",
            new String[]{"A technique to overcome the same-origin policy for JSON requests", "A way to add extra padding to JSON data", "A method to parse JSON strings", "A JavaScript library for JSON manipulation"},
            "A technique to overcome the same-origin policy for JSON requests",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'NaN' value in JSON?",
            new String[]{"To indicate the start of a JSON object", "To represent a non-numeric value", "To denote the end of a JSON array", "JSON does not support 'NaN' values"},
            "To represent a non-numeric value",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, what is the purpose of the 'undefined' value?",
            new String[]{"To indicate the start of a JSON object", "To represent an undefined value", "To denote the end of a JSON array", "JSON does not support 'undefined' values"},
            "JSON does not support 'undefined' values",
            "JSON"
            ),
            new QuestionModel(
            "What is JSON-RPC?",
            new String[]{"A remote procedure call (RPC) protocol encoded in JSON", "A JavaScript library for handling JSON requests", "A JSON data format for storing RPC data", "A JSON-based protocol for remote debugging"},
            "A remote procedure call (RPC) protocol encoded in JSON",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON Web Tokens (JWT)?",
            new String[]{"To securely transmit information between parties as a JSON object", "To store JSON data on web servers", "To validate JSON data structures", "To compress JSON data for transmission"},
            "To securely transmit information between parties as a JSON object",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, what is the purpose of the 'Infinity' value?",
            new String[]{"To represent an infinite loop", "To denote the end of a JSON array", "To represent positive infinity", "JSON does not support 'Infinity' values"},
            "To represent positive infinity",
            "JSON"
            ),
            new QuestionModel(
            "What is JSON Schema validation?",
            new String[]{"A way to validate JSON data against a specified schema", "A method to encrypt JSON data", "A process to convert XML data to JSON", "A way to create JSON data from a schema"},
            "A way to validate JSON data against a specified schema",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'JSON.stringify()' method's second argument?",
            new String[]{"To specify the separator between key-value pairs", "To provide a default value for missing keys", "To set the indentation for formatting", "To specify the encoding for special characters"},
            "To set the indentation for formatting",
            "JSON"
            ),
            new QuestionModel(
            "In JSON, what is the purpose of the 'Infinity' value?",
            new String[]{"To represent an infinite loop", "To denote the end of a JSON array", "To represent negative infinity", "JSON does not support 'Infinity' values"},
            "To represent negative infinity",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON Schema?",
            new String[]{"To define the structure and validation rules for JSON data", "To create a JSON object from a schema", "To convert XML data to JSON format", "To validate JavaScript objects"},
            "To define the structure and validation rules for JSON data",
            "JSON"
            ),
            new QuestionModel(
            "What is JSON-RPC?",
            new String[]{"A protocol for making remote procedure calls encoded in JSON", "A JavaScript library for handling JSON requests", "A JSON data format for storing RPC data", "A JSON-based protocol for remote debugging"},
            "A protocol for making remote procedure calls encoded in JSON",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'NaN' value in JSON?",
            new String[]{"To represent a non-numeric value", "To indicate the start of a JSON object", "To denote the end of a JSON array", "JSON does not support 'NaN' values"},
            "To represent a non-numeric value",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON Web Tokens (JWT)?",
            new String[]{"To securely transmit information between parties as a JSON object", "To store JSON data on web servers", "To validate JSON data structures", "To compress JSON data for transmission"},
            "To securely transmit information between parties as a JSON object",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'undefined' value in JSON?",
            new String[]{"To indicate the start of a JSON object", "To represent an undefined value", "To denote the end of a JSON array", "JSON does not support 'undefined' values"},
            "JSON does not support 'undefined' values",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSONP (JSON with Padding)?",
            new String[]{"A technique to overcome the same-origin policy for JSON requests", "A way to add extra padding to JSON data", "A method to parse JSON strings", "A JavaScript library for JSON manipulation"},
            "A technique to overcome the same-origin policy for JSON requests",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON Schema validation?",
            new String[]{"A way to validate JSON data against a specified schema", "A method to encrypt JSON data", "A process to convert XML data to JSON", "A way to create JSON data from a schema"},
            "A way to validate JSON data against a specified schema",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON-RPC?",
            new String[]{"A protocol for making remote procedure calls encoded in JSON", "A JavaScript library for handling JSON requests", "A JSON data format for storing RPC data", "A JSON-based protocol for remote debugging"},
            "A protocol for making remote procedure calls encoded in JSON",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'NaN' value in JSON?",
            new String[]{"To represent a non-numeric value", "To indicate the start of a JSON object", "To denote the end of a JSON array", "JSON does not support 'NaN' values"},
            "To represent a non-numeric value",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON Web Tokens (JWT)?",
            new String[]{"To securely transmit information between parties as a JSON object", "To store JSON data on web servers", "To validate JSON data structures", "To compress JSON data for transmission"},
            "To securely transmit information between parties as a JSON object",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of the 'undefined' value in JSON?",
            new String[]{"To indicate the start of a JSON object", "To represent an undefined value", "To denote the end of a JSON array", "JSON does not support 'undefined' values"},
            "JSON does not support 'undefined' values",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSONP (JSON with Padding)?",
            new String[]{"A technique to overcome the same-origin policy for JSON requests", "A way to add extra padding to JSON data", "A method to parse JSON strings", "A JavaScript library for JSON manipulation"},
            "A technique to overcome the same-origin policy for JSON requests",
            "JSON"
            ),
            new QuestionModel(
            "What is the purpose of JSON Schema validation?",
            new String[]{"A way to validate JSON data against a specified schema", "A method to encrypt JSON data", "A process to convert XML data to JSON", "A way to create JSON data from a schema"},
            "A way to validate JSON data against a specified schema",
            "JSON"
            ),
            new QuestionModel(
            "What does JSX stand for?",
            new String[]{"JavaScript XML", "Java XML", "JavaScript Extension", "JavaScript Syntax Extension"},
            "JavaScript XML",
            "JSX"
            ),
            new QuestionModel(
            "Which library is commonly used with JSX to build user interfaces in React?",
            new String[]{"Vue.js", "Angular", "Ember.js", "React"},
            "React",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render a variable within JSX markup?",
            new String[]{"<variable>", "{variable}", "$variable", "<{variable}>"},
            "{variable}",
            "JSX"
            ),
            new QuestionModel(
            "What is the file extension typically used for JSX files?",
            new String[]{".js", ".jsx", ".html", ".tsx"},
            ".jsx",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX?",
            new String[]{"To define JavaScript variables", "To define HTML elements within JavaScript", "To define CSS styles within JavaScript", "To define comments within JavaScript"},
            "To define HTML elements within JavaScript",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, what syntax is used to create a React element?",
            new String[]{"<ReactElement>", "{ReactElement}", "[ReactElement]", "React.createElement()"},
            "React.createElement()",
            "JSX"
            ),
            new QuestionModel(
            "Which JSX expression is used to insert a line break in JSX?",
            new String[]{"<br>", "<newline>", "<lb>", "{linebreak}"},
            "<br>",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you add comments?",
            new String[]{"<!-- Comment -->", "// Comment", "/* Comment */", "{/* Comment */}"},
            "{/* Comment */}",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of the 'ReactDOM.render' method in React?",
            new String[]{"To render a component to the DOM", "To define CSS styles", "To create a new React application", "To handle user events"},
            "To render a component to the DOM",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you use inline styles?",
            new String[]{"<style></style> tags", "Using the 'style' attribute", "By importing external CSS files", "Using JavaScript functions"},
            "Using the 'style' attribute",
            "JSX"
            ),
            new QuestionModel(
            "Which JSX element is used to render a component's children?",
            new String[]{"<content>", "<children>", "<slots>", "<>{children}</>"},
            "<>{children}</>",
            "JSX"
            ),
            new QuestionModel(
            "What is JSX transpilation?",
            new String[]{"A process of converting JSX code to plain JavaScript", "A process of optimizing React applications", "A process of compressing JSX files", "A process of generating JSX documentation"},
            "A process of converting JSX code to plain JavaScript",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of 'props' in a React component?",
            new String[]{"To define CSS styles", "To manage state", "To pass data to a component", "To define event handlers"},
            "To pass data to a component",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of 'state' in a React component?",
            new String[]{"To define CSS styles", "To pass data to a component", "To manage component-specific data", "To define event handlers"},
            "To manage component-specific data",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you use conditional rendering?",
            new String[]{"Using 'if' statements", "Using the 'render' attribute", "Using the 'condition' attribute", "Using ternary operators"},
            "Using ternary operators",
            "JSX"
            ),
            new QuestionModel(
            "What is JSX syntactic sugar?",
            new String[]{"A way to write JSX with fewer characters", "A form of JSX that tastes sweet", "A type of JSX optimization", "A way to write HTML without JSX"},
            "A way to write JSX with fewer characters",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render a list of items using the 'map' function?",
            new String[]{"Using 'for' loops", "Using the 'list' attribute", "Using the 'renderList' function", "Using the 'map' method"},
            "Using the 'map' method",
            "JSX"
            ),
            new QuestionModel(
            "What is JSX interpolation?",
            new String[]{"A way to insert JSX into an HTML file", "A way to insert HTML into a JSX file", "A way to insert variables into JSX code", "A way to insert comments into JSX code"},
            "A way to insert variables into JSX code",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, what is the purpose of the 'key' attribute when rendering a list of elements?",
            new String[]{"It defines the element's position in the list", "It defines a unique identifier for each element", "It sets the CSS style for each element", "It controls the element's visibility"},
            "It defines a unique identifier for each element",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering a component in React?",
            new String[]{"<Component />", "Component()", "renderComponent()", "{Component}", "{Component()}"},
            "<Component />",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you pass props to a child component?",
            new String[]{"By defining props directly in the child component", "By using the 'props' attribute in the parent component", "By using the 'this.props' syntax in the parent component", "By using the 'children' attribute in the parent component"},
            "By using the 'props' attribute in the parent component",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX fragments?",
            new String[]{"To create a fragment of JavaScript code", "To group multiple JSX elements without a parent element", "To create a new React component", "To define a JavaScript function"},
            "To group multiple JSX elements without a parent element",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render HTML entities such as '&lt;' and '&amp;'?",
            new String[]{"Use the HTML entities directly", "Use the 'entities' attribute", "Use the 'htmlEntities' function", "Use double curly braces"},
            "Use the HTML entities directly",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering a self-closing tag?",
            new String[]{"<SelfClosingTag>", "<SelfClosingTag />", "<SelfClosingTag></SelfClosingTag>", "<SelfClosingTag></>"},
            "<SelfClosingTag />",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX prop spreading?",
            new String[]{"To create new props", "To merge multiple props into one", "To delete props", "To access props from a child component"},
            "To merge multiple props into one",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you add event handlers to elements?",
            new String[]{"Using 'if' statements", "Using the 'event' attribute", "Using the 'addEventListener' method", "Using the 'on' syntax"},
            "Using the 'on' syntax",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'key' prop in list rendering?",
            new String[]{"To define the element's content", "To control the element's visibility", "To define a unique identifier for each list item", "To style the list items"},
            "To define a unique identifier for each list item",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for embedding JavaScript expressions?",
            new String[]{"{{ expression }}", "{( expression )}", "{ expression }", "<% expression %>"},
            "{ expression }",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render a component conditionally using 'if' statements?",
            new String[]{"<If condition={condition}>", "{if (condition) { ... }}", "{condition ? <Component /> : null}", "<RenderIf condition={condition} />"},
            "{condition ? <Component /> : null}",
            "JSX"
            ),
            new QuestionModel(
            "What is JSX prop drilling?",
            new String[]{"A technique for passing data from parent to child components", "A way to define CSS styles in JSX", "A method for handling form events", "A way to handle component state"},
            "A technique for passing data from parent to child components",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you create a comment that won't be rendered to the DOM?",
            new String[]{"<!-- Comment -->", "{/* Comment */}", "// Comment", "/* Comment */"},
            "{/* Comment */}",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'className' attribute?",
            new String[]{"To set the component's name", "To specify the component's class", "To define the component's ID", "To style the component"},
            "To specify the component's class",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'aria-label' attribute?",
            new String[]{"To define the component's label", "To add accessibility information to an element", "To specify the component's ID", "To create a clickable element"},
            "To add accessibility information to an element",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering a component with conditional rendering?",
            new String[]{"<ConditionalComponent />", "<ConditionalComponent condition={true} />", "{condition ? <Component /> : null}", "<Component condition={true} />"},
            "{condition ? <Component /> : null}",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'ref' attribute?",
            new String[]{"To define the component's reference", "To specify the component's ID", "To create a clickable element", "To add accessibility information to an element"},
            "To define the component's reference",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render a list of items without a parent element?",
            new String[]{"Wrap them in a <div> element", "Use the 'map' method with a wrapper element", "Use fragments or the empty angle brackets <>...</>", "It's not possible to render without a parent element"},
            "Use fragments or the empty angle brackets <>...</>",
            "JSX"
            ),
            new QuestionModel(
            "What is JSX in the context of React?",
            new String[]{"A programming language", "A markup language", "A JavaScript extension that allows HTML-like syntax", "A data storage format"},
            "A JavaScript extension that allows HTML-like syntax",
            "JSX"
            ),
            new QuestionModel(
            "What does JSX transpiler do?",
            new String[]{"Transpiles JSX code into plain JavaScript", "Transpiles JavaScript code into JSX", "Transpiles HTML code into JSX", "Transpiles CSS code into JSX"},
            "Transpiles JSX code into plain JavaScript",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering a component with props?",
            new String[]{"<Component {props} />", "<Component props />", "<Component {...props} />", "<Component props={props} />"},
            "<Component {...props} />",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render a component only if a condition is true?",
            new String[]{"<Component />", "{if (condition) { <Component /> }}", "{condition ? <Component /> : null}", "<ConditionalComponent condition={true} />"},
            "{condition ? <Component /> : null}",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of the 'key' prop when rendering a list of elements in JSX?",
            new String[]{"To specify the element's ID", "To set the CSS class for each element", "To define a unique identifier for each element", "To define the element's content"},
            "To define a unique identifier for each element",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render HTML tags?",
            new String[]{"<html>", "<div>", "{<html>}", "{div}", "{<div>}", "{</div>}"},
            "<div>",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering a component with a specific CSS class?",
            new String[]{"<Component class='my-class' />", "<Component className='my-class' />", "<Component style='my-class' />", "<Component class('my-class') />"},
            "<Component className='my-class' />",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you render a list of items using the 'map' method?",
            new String[]{"Using 'for' loops", "Using the 'list' attribute", "Using the 'renderList' function", "Using the 'map' method"},
            "Using the 'map' method",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'dangerouslySetInnerHTML' attribute?",
            new String[]{"To set the component's HTML content safely", "To define CSS styles", "To add accessibility information to an element", "To create a clickable element"},
            "To set the component's HTML content safely",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering an element with inline styles?",
            new String[]{"<div style={styles}>", "<div styles={styles}>", "<div style={styles} />", "<div inlineStyles={styles} />"},
            "<div style={styles} />",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering a self-closing tag with attributes?",
            new String[]{"<SelfClosingTag>", "<SelfClosingTag />", "<SelfClosingTag></SelfClosingTag>", "<SelfClosingTag></>"},
            "<SelfClosingTag />",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you add inline comments?",
            new String[]{"<!-- Comment -->", "{/* Comment */}", "// Comment", "/* Comment */"},
            "// Comment",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'aria-hidden' attribute?",
            new String[]{"To define the component's label", "To add accessibility information to an element", "To specify the component's ID", "To create a clickable element"},
            "To add accessibility information to an element",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you use a variable within JSX markup?",
            new String[]{"<variable>", "{variable}", "$variable", "<{variable}>"},
            "{variable}",
            "JSX"
            ),
            new QuestionModel(
            "What is the JSX syntax for rendering an image with a 'src' attribute?",
            new String[]{"<img source='image.jpg' />", "<img src='image.jpg' />", "<image src='image.jpg' />", "<img file='image.jpg' />"},
            "<img src='image.jpg' />",
            "JSX"
            ),
            new QuestionModel(
            "What is JSX prop validation in React?",
            new String[]{"A process of validating user input", "A process of checking prop types to ensure they are as expected", "A process of optimizing React applications", "A process of transpiling JSX"},
            "A process of checking prop types to ensure they are as expected",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'data-' attributes?",
            new String[]{"To define the component's data structure", "To add accessibility information to an element", "To specify custom data attributes for elements", "To create a clickable element"},
            "To specify custom data attributes for elements",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you use conditional rendering with multiple cases?",
            new String[]{"Using 'if' statements", "Using 'switch' statements", "Using the 'render' attribute", "Using 'ternary' operators"},
            "Using 'switch' statements",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of JSX 'aria-labelledby' attribute?",
            new String[]{"To define the component's label", "To add accessibility information to an element", "To specify the component's ID", "To create a clickable element"},
            "To specify the component's ID",
            "JSX"
            ),
            new QuestionModel(
            "In JSX, how do you escape HTML characters?",
            new String[]{"Using 'escapeHTML' function", "Using double curly braces", "Using 'dangerouslySetInnerHTML'", "Using 'htmlEscape' attribute"},
            "Using 'dangerouslySetInnerHTML'",
            "JSX"
            ),
            new QuestionModel(
            "What is Node.js?",
            new String[]{"A JavaScript runtime environment", "A front-end framework", "A database management system", "A markup language"},
            "A JavaScript runtime environment",
            "JSX"
            ),
            new QuestionModel(
            "Which programming language is primarily used for writing Node.js applications?",
            new String[]{"JavaScript", "Java", "Python", "C++"},
            "JavaScript",
            "JSX"
            ),
            new QuestionModel(
            "What is the primary use of the 'npm' command in Node.js?",
            new String[]{"To manage and install packages", "To create HTML templates", "To define CSS styles", "To configure the compiler"},
            "To manage and install packages",
            "JSX"
            ),
            new QuestionModel(
            "What is the core module in Node.js used for working with files and directories?",
            new String[]{"'fs' (File System)", "'http' (HTTP)", "'url' (URL)", "'os' (Operating System)"},
            "'fs' (File System)",
            "JSX"
            ),
            new QuestionModel(
            "How do you import a core module in a Node.js application?",
            new String[]{"Using the 'import' keyword", "Using the 'require' function", "Using the 'include' statement", "Using the 'load' command"},
            "Using the 'require' function",
            "JSX"
            ),
            new QuestionModel(
            "What is 'callback hell' in the context of Node.js?",
            new String[]{"Excessive nesting of callback functions", "A popular Node.js framework", "A database management system", "A form of code optimization"},
            "Excessive nesting of callback functions",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of the 'event loop' in Node.js?",
            new String[]{"To handle asynchronous operations", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To handle asynchronous operations",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' short for?",
            new String[]{"Node Package Manager", "Network Protocol Module", "Node Program Manager", "Node Package Module"},
            "Node Package Manager",
            "JSX"
            ),
            new QuestionModel(
            "Which Node.js module is used for creating web servers?",
            new String[]{"'fs' (File System)", "'http' (HTTP)", "'url' (URL)", "'os' (Operating System)"},
            "'http' (HTTP)",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Express.js'?",
            new String[]{"A popular Node.js web framework", "A JavaScript library for front-end development", "A database management system", "A markup language"},
            "A popular Node.js web framework",
            "JSX"
            ),
            new QuestionModel(
            "What is 'middleware' in the context of Express.js?",
            new String[]{"Functions that handle requests before reaching route handlers", "A form of code optimization", "A type of database", "A way to create HTML templates"},
            "Functions that handle requests before reaching route handlers",
            "JSX"
            ),
            new QuestionModel(
            "Which HTTP method is typically used for fetching data in a RESTful API?",
            new String[]{"GET", "POST", "PUT", "DELETE"},
            "GET",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm init' used for in Node.js?",
            new String[]{"To initialize a new Node.js project", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To initialize a new Node.js project",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm install' used for in Node.js?",
            new String[]{"To install packages and their dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To install packages and their dependencies",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm start' used for in Node.js?",
            new String[]{"To start a Node.js application", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To start a Node.js application",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm run' used for in Node.js?",
            new String[]{"To run custom scripts defined in 'package.json'", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To run custom scripts defined in 'package.json'",
            "JSX"
            ),
            new QuestionModel(
            "What is the purpose of 'npm scripts' in 'package.json'?",
            new String[]{"To define custom command-line scripts", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To define custom command-line scripts",
            "JSX"
            ),
            new QuestionModel(
            "What is 'async/await' in Node.js used for?",
            new String[]{"To work with asynchronous code in a synchronous-style", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To work with asynchronous code in a synchronous-style",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Promisify' in Node.js?",
            new String[]{"A pattern for converting callback-based functions to Promise-based functions", "A JavaScript framework", "A type of database", "A markup language"},
            "A pattern for converting callback-based functions to Promise-based functions",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm audit' used for in Node.js?",
            new String[]{"To check for and report vulnerabilities in project dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To check for and report vulnerabilities in project dependencies",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npx' in Node.js used for?",
            new String[]{"To run binaries from packages", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To run binaries from packages",
            "JSX"
            ),
            new QuestionModel(
            "What is 'package-lock.json' used for in Node.js projects?",
            new String[]{"To lock the version of each package's dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To lock the version of each package's dependencies",
            "JSX"
            ),
            new QuestionModel(
            "What is the 'exports' object used for in a Node.js module?",
            new String[]{"To make functions and variables available for use in other modules", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To make functions and variables available for use in other modules",
            "JSX"
            ),
            new QuestionModel(
            "What is 'CommonJS' in Node.js?",
            new String[]{"A module system used for defining and importing modules", "A JavaScript framework", "A type of database", "A markup language"},
            "A module system used for defining and importing modules",
            "JSX"
            ),
            new QuestionModel(
            "What is 'V8' in the context of Node.js?",
            new String[]{"The JavaScript engine used by Node.js", "A JavaScript framework", "A type of database", "A markup language"},
            "The JavaScript engine used by Node.js",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Buffer' in Node.js used for?",
            new String[]{"To handle binary data", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To handle binary data",
            "JSX"
            ),
            new QuestionModel(
            "What is the Node.js 'util' module used for?",
            new String[]{"To provide utility functions", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To provide utility functions",
            "JSX"
            ),
            new QuestionModel(
            "What is 'child_process' in Node.js used for?",
            new String[]{"To create and manage child processes", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create and manage child processes",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm link' used for in Node.js?",
            new String[]{"To create a symbolic link to a package", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create a symbolic link to a package",
            "JSX"
            ),
            new QuestionModel(
            "What is 'RESTful API' in Node.js used for?",
            new String[]{"To create web services with a standard architecture", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create web services with a standard architecture",
            "JSX"
            ),
            new QuestionModel(
            "What is 'dotenv' used for in Node.js applications?",
            new String[]{"To load environment variables from a file", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To load environment variables from a file",
            "JSX"
            ),
            new QuestionModel(
            "What is the 'Cluster' module in Node.js used for?",
            new String[]{"To create a cluster of Node.js processes", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create a cluster of Node.js processes",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm publish' used for in Node.js?",
            new String[]{"To publish a package to the npm registry", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To publish a package to the npm registry",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm update' used for in Node.js?",
            new String[]{"To update project dependencies to their latest versions", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To update project dependencies to their latest versions",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm uninstall' used for in Node.js?",
            new String[]{"To remove a package from a project", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To remove a package from a project",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm outdated' used for in Node.js?",
            new String[]{"To check for outdated project dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To check for outdated project dependencies",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm prune' used for in Node.js?",
            new String[]{"To remove unused packages from 'node_modules'", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To remove unused packages from 'node_modules'",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm script' used for in Node.js 'package.json'?",
            new String[]{"To define custom command-line scripts", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To define custom command-line scripts",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in server-side development?",
            new String[]{"Building scalable web applications", "Creating desktop applications", "Running JavaScript in browsers", "Editing images"},
            "Building scalable web applications",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in Node.js projects?",
            new String[]{"Managing project dependencies", "Designing user interfaces", "Testing database connections", "Creating animations"},
            "Managing project dependencies",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in real-time applications?",
            new String[]{"Handling multiple concurrent connections", "Generating PDF documents", "Analyzing data", "Playing audio files"},
            "Handling multiple concurrent connections",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in front-end development?",
            new String[]{"Managing JavaScript libraries", "Creating server-side APIs", "Building databases", "Creating 3D graphics"},
            "Managing JavaScript libraries",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in building automation?",
            new String[]{"Running tasks and scripts", "Creating web pages", "Generating QR codes", "Analyzing data"},
            "Running tasks and scripts",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in IoT (Internet of Things) applications?",
            new String[]{"Controlling hardware devices", "Creating video games", "Managing user accounts", "Creating animations"},
            "Controlling hardware devices",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in continuous integration and deployment (CI/CD) pipelines?",
            new String[]{"Automating build and deployment processes", "Creating 3D models", "Managing databases", "Writing documentation"},
            "Automating build and deployment processes",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in microservices architecture?",
            new String[]{"Building and scaling microservices", "Designing user interfaces", "Analyzing data", "Playing audio files"},
            "Building and scaling microservices",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in project scaffolding?",
            new String[]{"Generating project templates", "Creating 3D animations", "Managing server infrastructure", "Analyzing code coverage"},
            "Generating project templates",
            "JSX"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in serverless computing?",
            new String[]{"Executing functions in response to events", "Creating video games", "Managing user accounts", "Creating animations"},
            "Executing functions in response to events",
            "JSX"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in dependency version management?",
            new String[]{"Updating and resolving version conflicts", "Creating web pages", "Generating QR codes", "Analyzing data"},
            "Updating and resolving version conflicts",
            "JSX"
            ),
            new QuestionModel(
            "What is Node.js?",
            new String[]{"A JavaScript runtime environment", "A front-end framework", "A database management system", "A markup language"},
            "A JavaScript runtime environment",
            "Node.js"
            ),
            new QuestionModel(
            "Which programming language is primarily used for writing Node.js applications?",
            new String[]{"JavaScript", "Java", "Python", "C++"},
            "JavaScript",
            "Node.js"
            ),
            new QuestionModel(
            "What is the primary use of the 'npm' command in Node.js?",
            new String[]{"To manage and install packages", "To create HTML templates", "To define CSS styles", "To configure the compiler"},
            "To manage and install packages",
            "Node.js"
            ),
            new QuestionModel(
            "What is the core module in Node.js used for working with files and directories?",
            new String[]{"'fs' (File System)", "'http' (HTTP)", "'url' (URL)", "'os' (Operating System)"},
            "'fs' (File System)",
            "Node.js"
            ),
            new QuestionModel(
            "How do you import a core module in a Node.js application?",
            new String[]{"Using the 'import' keyword", "Using the 'require' function", "Using the 'include' statement", "Using the 'load' command"},
            "Using the 'require' function",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'callback hell' in the context of Node.js?",
            new String[]{"Excessive nesting of callback functions", "A popular Node.js framework", "A database management system", "A form of code optimization"},
            "Excessive nesting of callback functions",
            "Node.js"
            ),
            new QuestionModel(
            "What is the purpose of the 'event loop' in Node.js?",
            new String[]{"To handle asynchronous operations", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To handle asynchronous operations",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' short for?",
            new String[]{"Node Package Manager", "Network Protocol Module", "Node Program Manager", "Node Package Module"},
            "Node Package Manager",
            "Node.js"
            ),
            new QuestionModel(
            "Which Node.js module is used for creating web servers?",
            new String[]{"'fs' (File System)", "'http' (HTTP)", "'url' (URL)", "'os' (Operating System)"},
            "'http' (HTTP)",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Express.js'?",
            new String[]{"A popular Node.js web framework", "A JavaScript library for front-end development", "A database management system", "A markup language"},
            "A popular Node.js web framework",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'middleware' in the context of Express.js?",
            new String[]{"Functions that handle requests before reaching route handlers", "A form of code optimization", "A type of database", "A way to create HTML templates"},
            "Functions that handle requests before reaching route handlers",
            "Node.js"
            ),
            new QuestionModel(
            "Which HTTP method is typically used for fetching data in a RESTful API?",
            new String[]{"GET", "POST", "PUT", "DELETE"},
            "GET",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm init' used for in Node.js?",
            new String[]{"To initialize a new Node.js project", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To initialize a new Node.js project",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm install' used for in Node.js?",
            new String[]{"To install packages and their dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To install packages and their dependencies",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm start' used for in Node.js?",
            new String[]{"To start a Node.js application", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To start a Node.js application",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm run' used for in Node.js?",
            new String[]{"To run custom scripts defined in 'package.json'", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To run custom scripts defined in 'package.json'",
            "Node.js"
            ),
            new QuestionModel(
            "What is the purpose of 'npm scripts' in 'package.json'?",
            new String[]{"To define custom command-line scripts", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To define custom command-line scripts",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'async/await' in Node.js used for?",
            new String[]{"To work with asynchronous code in a synchronous-style", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To work with asynchronous code in a synchronous-style",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Promisify' in Node.js?",
            new String[]{"A pattern for converting callback-based functions to Promise-based functions", "A JavaScript framework", "A type of database", "A markup language"},
            "A pattern for converting callback-based functions to Promise-based functions",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm audit' used for in Node.js?",
            new String[]{"To check for and report vulnerabilities in project dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To check for and report vulnerabilities in project dependencies",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npx' in Node.js used for?",
            new String[]{"To run binaries from packages", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To run binaries from packages",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'package-lock.json' used for in Node.js projects?",
            new String[]{"To lock the version of each package's dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To lock the version of each package's dependencies",
            "Node.js"
            ),
            new QuestionModel(
            "What is the 'exports' object used for in a Node.js module?",
            new String[]{"To make functions and variables available for use in other modules", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To make functions and variables available for use in other modules",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'CommonJS' in Node.js?",
            new String[]{"A module system used for defining and importing modules", "A JavaScript framework", "A type of database", "A markup language"},
            "A module system used for defining and importing modules",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'V8' in the context of Node.js?",
            new String[]{"The JavaScript engine used by Node.js", "A JavaScript framework", "A type of database", "A markup language"},
            "The JavaScript engine used by Node.js",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Buffer' in Node.js used for?",
            new String[]{"To handle binary data", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To handle binary data",
            "Node.js"
            ),
            new QuestionModel(
            "What is the Node.js 'util' module used for?",
            new String[]{"To provide utility functions", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To provide utility functions",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'child_process' in Node.js used for?",
            new String[]{"To create and manage child processes", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create and manage child processes",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm link' used for in Node.js?",
            new String[]{"To create a symbolic link to a package", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create a symbolic link to a package",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'RESTful API' in Node.js used for?",
            new String[]{"To create web services with a standard architecture", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create web services with a standard architecture",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'dotenv' used for in Node.js applications?",
            new String[]{"To load environment variables from a file", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To load environment variables from a file",
            "Node.js"
            ),
            new QuestionModel(
            "What is the 'Cluster' module in Node.js used for?",
            new String[]{"To create a cluster of Node.js processes", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create a cluster of Node.js processes",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm publish' used for in Node.js?",
            new String[]{"To publish a package to the npm registry", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To publish a package to the npm registry",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm update' used for in Node.js?",
            new String[]{"To update project dependencies to their latest versions", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To update project dependencies to their latest versions",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm uninstall' used for in Node.js?",
            new String[]{"To remove a package from a project", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To remove a package from a project",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm outdated' used for in Node.js?",
            new String[]{"To check for outdated project dependencies", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To check for outdated project dependencies",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm prune' used for in Node.js?",
            new String[]{"To remove unused packages from 'node_modules'", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To remove unused packages from 'node_modules'",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm script' used for in Node.js 'package.json'?",
            new String[]{"To define custom command-line scripts", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To define custom command-line scripts",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in server-side development?",
            new String[]{"Building scalable web applications", "Creating desktop applications", "Running JavaScript in browsers", "Editing images"},
            "Building scalable web applications",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in Node.js projects?",
            new String[]{"Managing project dependencies", "Designing user interfaces", "Testing database connections", "Creating animations"},
            "Managing project dependencies",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in real-time applications?",
            new String[]{"Handling multiple concurrent connections", "Generating PDF documents", "Analyzing data", "Playing audio files"},
            "Handling multiple concurrent connections",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in front-end development?",
            new String[]{"Managing JavaScript libraries", "Creating server-side APIs", "Building databases", "Creating 3D graphics"},
            "Managing JavaScript libraries",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in building automation?",
            new String[]{"Running tasks and scripts", "Creating web pages", "Generating QR codes", "Analyzing data"},
            "Running tasks and scripts",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in IoT (Internet of Things) applications?",
            new String[]{"Controlling hardware devices", "Creating video games", "Managing user accounts", "Creating animations"},
            "Controlling hardware devices",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in continuous integration and deployment (CI/CD) pipelines?",
            new String[]{"Automating build and deployment processes", "Creating 3D models", "Managing databases", "Writing documentation"},
            "Automating build and deployment processes",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in microservices architecture?",
            new String[]{"Building and scaling microservices", "Designing user interfaces", "Analyzing data", "Playing audio files"},
            "Building and scaling microservices",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in project scaffolding?",
            new String[]{"Generating project templates", "Creating 3D animations", "Managing server infrastructure", "Analyzing code coverage"},
            "Generating project templates",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'Node.js' commonly used for in serverless computing?",
            new String[]{"Executing functions in response to events", "Creating video games", "Managing user accounts", "Creating animations"},
            "Executing functions in response to events",
            "Node.js"
            ),
            new QuestionModel(
            "What is 'npm' commonly used for in dependency version management?",
            new String[]{"Updating and resolving version conflicts", "Creating web pages", "Generating QR codes", "Analyzing data"},
            "Updating and resolving version conflicts",
            "Node.js"
            ),
            new QuestionModel(
            "What does PHP stand for?",
            new String[]{"Personal Home Page", "Hypertext Markup Language", "Private Hosting Platform", "Programming Hyperlinks and Pages"},
            "Personal Home Page",
            "PHP"
            ),
            new QuestionModel(
            "Which of the following is NOT a data type in PHP?",
            new String[]{"int", "string", "boolean", "float", "double"},
            "double",
            "PHP"
            ),
            new QuestionModel(
            "What is the default file extension for PHP files?",
            new String[]{".html", ".php", ".web", ".xml"},
            ".php",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you start a single-line comment?",
            new String[]{"<!--", "//", "/*", "#"},
            "//",
            "PHP"
            ),
            new QuestionModel(
            "Which function in PHP is used to check if a file exists?",
            new String[]{"file_exists()", "is_file()", "file_check()", "file_presence()"},
            "file_exists()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP function 'echo'?",
            new String[]{"To output content to the browser", "To define a variable", "To create an array", "To perform arithmetic calculations"},
            "To output content to the browser",
            "PHP"
            ),
            new QuestionModel(
            "Which of the following is used to concatenate two strings in PHP?",
            new String[]{"+", ".", ",", "&"},
            ".",
            "PHP"
            ),
            new QuestionModel(
            "What does the PHP 'include' function do?",
            new String[]{"It imports an external PHP file into the current script", "It checks if a variable is defined", "It redirects the user to a different URL", "It creates a new directory"},
            "It imports an external PHP file into the current script",
            "PHP"
            ),
            new QuestionModel(
            "What is the correct way to start a PHP block?",
            new String[]{"<php>", "<?php>", "<script>", "<?script>"},
            "<?php>",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you declare a constant?",
            new String[]{"Using the 'var' keyword", "Using the 'let' keyword", "Using the 'define' function", "Using the 'constant' function"},
            "Using the 'define' function",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to get the length of a string?",
            new String[]{"strlen()", "length()", "string_length()", "str_length()"},
            "strlen()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'header' function?",
            new String[]{"To set HTTP response headers", "To create HTML headers", "To define a function", "To set session cookies"},
            "To set HTTP response headers",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you declare a variable?",
            new String[]{"Using the 'var' keyword", "Using the 'let' keyword", "Using the 'const' keyword", "Simply by assigning a value"},
            "Simply by assigning a value",
            "PHP"
            ),
            new QuestionModel(
            "What is the result of adding a number and a string in PHP?",
            new String[]{"A string", "An error", "A number", "A boolean"},
            "A string",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP superglobal array is used to collect form data after submitting an HTML form?",
            new String[]{"$_GET", "$_POST", "$_REQUEST", "$_FORM"},
            "$_POST",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'mysqli_connect' function?",
            new String[]{"To connect to a MySQL database", "To create a new PHP file", "To set session cookies", "To check if a file exists"},
            "To connect to a MySQL database",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to remove whitespace or other predefined characters from the beginning and end of a string?",
            new String[]{"trim()", "strip()", "clean()", "remove()"},
            "trim()",
            "PHP"
            ),
            new QuestionModel(
            "What is the result of using '===' to compare two values in PHP?",
            new String[]{"Strict type and value equality", "Loose type equality", "Loose value equality", "Strict type equality"},
            "Strict type and value equality",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to open a file for reading?",
            new String[]{"fopen()", "file_open()", "readfile()", "open_file()"},
            "fopen()",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you start a multi-line comment?",
            new String[]{"<!--", "//", "/*", "#"},
            "/*",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'isset' function?",
            new String[]{"To check if a variable is set and is not NULL", "To set the value of a variable", "To create a new variable", "To display the value of a variable"},
            "To check if a variable is set and is not NULL",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to close a MySQL database connection?",
            new String[]{"mysqli_close()", "mysql_close()", "close_connection()", "disconnect()"},
            "mysqli_close()",
            "PHP"
            ),
            new QuestionModel(
            "What is the result of using '==' to compare two values in PHP?",
            new String[]{"Loose value equality", "Strict type equality", "Strict type and value equality", "Loose type equality"},
            "Loose value equality",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP superglobal array is used to retrieve information about file uploads?",
            new String[]{"$_GET", "$_POST", "$_FILES", "$_REQUEST"},
            "$_FILES",
            "PHP"
            ),
            new QuestionModel(
            "What does PHP's 'implode' function do?",
            new String[]{"Converts an array into a string", "Splits a string into an array", "Joins two arrays together", "Removes elements from an array"},
            "Converts an array into a string",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to redirect the user to another URL?",
            new String[]{"header('Location: new_url')", "redirect('new_url')", "location.href = 'new_url'", "goTo('new_url')"},
            "header('Location: new_url')",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'date' function?",
            new String[]{"To retrieve the current date and time", "To calculate mathematical expressions", "To format text", "To validate email addresses"},
            "To retrieve the current date and time",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to read a line from a file?",
            new String[]{"fread()", "file_read()", "readfile()", "read_line()"},
            "fgets()",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you define a function?",
            new String[]{"function myFunction()", "def myFunction():", "void myFunction()", "fn myFunction()"},
            "function myFunction()",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP superglobal array is used to manage sessions?",
            new String[]{"$_SESSION", "$_COOKIE", "$_REQUEST", "$_SERVER"},
            "$_SESSION",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'array_push' function?",
            new String[]{"To remove an element from an array", "To add elements to the end of an array", "To check if an array is empty", "To reverse the elements of an array"},
            "To add elements to the end of an array",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to remove the last element from an array?",
            new String[]{"array_pop()", "array_remove()", "array_shift()", "array_unshift()"},
            "array_pop()",
            "PHP"
            ),
            new QuestionModel(
            "What does PHP's 'json_encode' function do?",
            new String[]{"Converts a JSON string to a PHP object", "Converts a PHP object to a JSON string", "Encodes a string using JSON format", "Decodes a JSON string to an array"},
            "Converts a PHP object to a JSON string",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, what is the purpose of the 'require' statement?",
            new String[]{"To include a file and halt execution if the file is not found", "To check if a variable is defined", "To create a new file", "To display the contents of a file"},
            "To include a file and halt execution if the file is not found",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to calculate the length of an array?",
            new String[]{"array_length()", "count()", "array_count()", "length()"},
            "count()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'unset' function?",
            new String[]{"To set a variable to NULL", "To remove a variable", "To create a new variable", "To check if a variable is set"},
            "To remove a variable",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to perform SQL queries on a MySQL database?",
            new String[]{"mysql_query()", "mysqli_query()", "sql_query()", "query()"},
            "mysqli_query()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'htmlspecialchars' function?",
            new String[]{"To validate email addresses", "To sanitize user input for HTML output", "To convert a string to uppercase", "To calculate mathematical expressions"},
            "To sanitize user input for HTML output",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP superglobal array is used to retrieve information about cookies?",
            new String[]{"$_GET", "$_POST", "$_COOKIE", "$_SESSION"},
            "$_COOKIE",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'array_merge' function?",
            new String[]{"To sort an array in ascending order", "To combine two or more arrays into one", "To remove duplicate values from an array", "To split an array into multiple arrays"},
            "To combine two or more arrays into one",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you declare a global variable within a function?",
            new String[]{"global $myVar;", "var $myVar;", "$myVar = global;", "declare global $myVar;"},
            "global $myVar;",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'substr' function?",
            new String[]{"To calculate mathematical expressions", "To remove an element from an array", "To retrieve a substring from a string", "To format text"},
            "To retrieve a substring from a string",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to sort an array in ascending order?",
            new String[]{"sort()", "asort()", "ksort()", "usort()"},
            "sort()",
            "PHP"
            ),
            new QuestionModel(
            "What does the PHP 'require_once' statement do?",
            new String[]{"Includes a file once and halts execution if the file is not found", "Includes a file multiple times", "Checks if a variable is defined once", "Sets a variable to NULL"},
            "Includes a file once and halts execution if the file is not found",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you declare a class?",
            new String[]{"class MyClass {}", "function MyClass() {}", "new Class MyClass() {}", "declare class MyClass() {}"},
            "class MyClass {}",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to check if a value exists in an array?",
            new String[]{"in_array()", "array_search()", "value_exists()", "array_check()"},
            "in_array()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'json_decode' function?",
            new String[]{"Converts a JSON string to a PHP object", "Converts a PHP object to a JSON string", "Encodes a string using JSON format", "Decodes a JSON string to an array"},
            "Converts a JSON string to a PHP object",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to encode a URL?",
            new String[]{"url_encode()", "encode_url()", "urlencode()", "url()"},
            "urlencode()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'foreach' loop?",
            new String[]{"To execute a block of code a specific number of times", "To iterate over the elements of an array", "To perform conditional checks", "To define a function"},
            "To iterate over the elements of an array",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP superglobal array is used to retrieve information about the server environment?",
            new String[]{"$_GET", "$_POST", "$_REQUEST", "$_SERVER"},
            "$_SERVER",
            "PHP"
            ),
            new QuestionModel(
            "What does the PHP 'array_unique' function do?",
            new String[]{"Sorts an array in ascending order", "Removes duplicate values from an array", "Combines two arrays into one", "Counts the number of elements in an array"},
            "Removes duplicate values from an array",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, what is the purpose of the 'static' keyword within a function?",
            new String[]{"To declare a variable as constant", "To declare a variable as global", "To create an instance of a class", "To preserve a variable's value between function calls"},
            "To preserve a variable's value between function calls",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to send email?",
            new String[]{"mail()", "send_mail()", "email_send()", "smtp_send()"},
            "mail()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'session_start' function?",
            new String[]{"To start a new PHP session", "To end a PHP session", "To check if a session variable exists", "To set a session cookie"},
            "To start a new PHP session",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to perform a case-insensitive string comparison?",
            new String[]{"str_compare()", "strcasecmp()", "string_compare()", "case_compare()"},
            "strcasecmp()",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you declare a constant with a case-insensitive name?",
            new String[]{"Using 'define' with the 'CASE_INSENSITIVE' flag", "Constants cannot have case-insensitive names", "Using 'const' with a 'case_insensitive' modifier", "Using 'define' with 'const'"},
            "Constants cannot have case-insensitive names",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'file_get_contents' function?",
            new String[]{"To create a new file", "To read the contents of a file into a string", "To check if a file exists", "To delete a file"},
            "To read the contents of a file into a string",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to format a number with grouped thousands?",
            new String[]{"number_format()", "format_number()", "group_number()", "thousands_format()"},
            "number_format()",
            "PHP"
            ),
            new QuestionModel(
            "What does the PHP 'count' function return when used with an empty array?",
            new String[]{"0", "null", "false", "an error"},
            "0",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP superglobal array is used to retrieve information about the client's user agent?",
            new String[]{"$_GET", "$_POST", "$_REQUEST", "$_SERVER"},
            "$_SERVER",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'array_shift' function?",
            new String[]{"To remove the first element from an array", "To add an element to the end of an array", "To reverse the elements of an array", "To remove duplicate values from an array"},
            "To remove the first element from an array",
            "PHP"
            ),
            new QuestionModel(
            "In PHP, how do you define a private class property?",
            new String[]{"Using the 'public' keyword", "Using the 'private' keyword", "Using the 'protected' keyword", "Class properties cannot be private"},
            "Using the 'private' keyword",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to retrieve the current timestamp?",
            new String[]{"now()", "current_time()", "time()", "timestamp()"},
            "time()",
            "PHP"
            ),
            new QuestionModel(
            "What is the purpose of the PHP 'array_key_exists' function?",
            new String[]{"To remove an element from an array", "To check if a variable is defined", "To check if a specific key exists in an array", "To calculate mathematical expressions"},
            "To check if a specific key exists in an array",
            "PHP"
            ),
            new QuestionModel(
            "Which PHP function is used to calculate the absolute value of a number?",
            new String[]{"abs()", "absolute()", "value()", "math_abs()"},
            "abs()",
            "PHP"
            ),
            new QuestionModel(
            "What is Python?",
            new String[]{"A high-level programming language", "A database management system", "A text editor", "A markup language"},
            "A high-level programming language",
            "Python"
            ),
            new QuestionModel(
            "Which programming paradigm does Python primarily support?",
            new String[]{"Object-oriented", "Procedural", "Functional", "Imperative"},
            "Object-oriented",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'print()' function used for?",
            new String[]{"To display output", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To display output",
            "Python"
            ),
            new QuestionModel(
            "How do you define a function in Python?",
            new String[]{"Using the 'def' keyword", "Using the 'function' keyword", "Using the 'func' keyword", "Using the 'define' keyword"},
            "Using the 'def' keyword",
            "Python"
            ),
            new QuestionModel(
            "What is an 'if' statement used for in Python?",
            new String[]{"Conditional execution of code", "Defining functions", "Creating loops", "Styling web pages"},
            "Conditional execution of code",
            "Python"
            ),
            new QuestionModel(
            "What is a 'for' loop used for in Python?",
            new String[]{"Iterating over a sequence of items", "Defining functions", "Creating conditions", "Manipulating databases"},
            "Iterating over a sequence of items",
            "Python"
            ),
            new QuestionModel(
            "What is the purpose of Python's 'range()' function?",
            new String[]{"To generate a sequence of numbers", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To generate a sequence of numbers",
            "Python"
            ),
            new QuestionModel(
            "How do you create a list in Python?",
            new String[]{"Using square brackets", "Using curly braces", "Using parentheses", "Using angle brackets"},
            "Using square brackets",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'append()' method used for with lists?",
            new String[]{"To add an element to the end of the list", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To add an element to the end of the list",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'len()' function used for?",
            new String[]{"To get the length of a sequence", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To get the length of a sequence",
            "Python"
            ),
            new QuestionModel(
            "What is 'Python Package Index (PyPI)'?",
            new String[]{"A repository of Python packages", "A Python development environment", "A database management system", "A web framework"},
            "A repository of Python packages",
            "Python"
            ),
            new QuestionModel(
            "What does 'PEP' stand for in Python's community?",
            new String[]{"Python Enhancement Proposal", "Python Enhancement Program", "Python Extended Package", "Python Error Prevention"},
            "Python Enhancement Proposal",
            "Python"
            ),
            new QuestionModel(
            "What is the purpose of 'virtualenv' in Python?",
            new String[]{"To create isolated Python environments", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create isolated Python environments",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'pip' used for?",
            new String[]{"To install Python packages", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To install Python packages",
            "Python"
            ),
            new QuestionModel(
            "What is 'Django' in Python used for?",
            new String[]{"A web framework", "A text editor", "A database management system", "A markup language"},
            "A web framework",
            "Python"
            ),
            new QuestionModel(
            "What is 'Flask' in Python used for?",
            new String[]{"A micro web framework", "A front-end framework", "A text editor", "A markup language"},
            "A micro web framework",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'dictionary' used for?",
            new String[]{"To store key-value pairs", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To store key-value pairs",
            "Python"
            ),
            new QuestionModel(
            "What is 'PEP 8' in Python?",
            new String[]{"Style guide for writing Python code", "A Python development environment", "A database management system", "A web framework"},
            "Style guide for writing Python code",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'tuple'?",
            new String[]{"An immutable sequence", "A mutable list", "A type of function", "A database management system"},
            "An immutable sequence",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'set' used for?",
            new String[]{"To store unique elements", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To store unique elements",
            "Python"
            ),
            new QuestionModel(
            "What is 'PEP 20' in Python known as?",
            new String[]{"The 'Zen of Python'", "A Python development environment", "A database management system", "A web framework"},
            "The 'Zen of Python'",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'lambda' function used for?",
            new String[]{"To create anonymous functions", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To create anonymous functions",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'import' statement used for?",
            new String[]{"To include modules in a Python script", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "To include modules in a Python script",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'try...except' block used for?",
            new String[]{"Error handling and exception catching", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Error handling and exception catching",
            "Python"
            ),
            new QuestionModel(
            "What is 'List Comprehension' in Python?",
            new String[]{"A concise way to create lists", "A Python development environment", "A database management system", "A web framework"},
            "A concise way to create lists",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'with' statement used for?",
            new String[]{"Resource management and context handling", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Resource management and context handling",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'os' module used for?",
            new String[]{"Operating system interaction", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Operating system interaction",
            "Python"
            ),
            new QuestionModel(
            "What is 'PEP 257' in Python?",
            new String[]{"Docstring conventions", "A Python development environment", "A database management system", "A web framework"},
            "Docstring conventions",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'asyncio' library used for?",
            new String[]{"Asynchronous I/O, event loops, and coroutines", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Asynchronous I/O, event loops, and coroutines",
            "Python"
            ),
            new QuestionModel(
            "What is 'pickle' in Python used for?",
            new String[]{"Serialization and deserialization of Python objects", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Serialization and deserialization of Python objects",
            "Python"
            ),
            new QuestionModel(
            "What is 'unittest' in Python used for?",
            new String[]{"A testing framework", "A Python development environment", "A database management system", "A web framework"},
            "A testing framework",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'os.path' module used for?",
            new String[]{"Path manipulation and file operations", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Path manipulation and file operations",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'datetime' module used for?",
            new String[]{"Working with dates and times", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Working with dates and times",
            "Python"
            ),
            new QuestionModel(
            "What is 'virtualenvwrapper' in Python used for?",
            new String[]{"A set of tools to manage virtual environments", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "A set of tools to manage virtual environments",
            "Python"
            ),
            new QuestionModel(
            "What is 'pipenv' in Python used for?",
            new String[]{"Dependency management for Python projects", "To define CSS styles", "To create loops in code", "To manage database connections"},
            "Dependency management for Python projects",
            "Python"
            ),
            new QuestionModel(
            "What is 'PyCharm'?",
            new String[]{"An integrated development environment (IDE) for Python", "A Python development environment", "A database management system", "A web framework"},
            "An integrated development environment (IDE) for Python",
            "Python"
            ),
            new QuestionModel(
            "What is 'Matplotlib' in Python used for?",
            new String[]{"A data visualization library", "A Python development environment", "A database management system", "A web framework"},
            "A data visualization library",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'Pandas' library used for?",
            new String[]{"Data manipulation and analysis", "A Python development environment", "A database management system", "A web framework"},
            "Data manipulation and analysis",
            "Python"
            ),
            new QuestionModel(
            "What is 'NumPy' in Python used for?",
            new String[]{"Numerical computing and array operations", "A Python development environment", "A database management system", "A web framework"},
            "Numerical computing and array operations",
            "Python"
            ),
            new QuestionModel(
            "What is 'pipx' in Python used for?",
            new String[]{"To install and run Python CLI tools in isolated environments", "A Python development environment", "A database management system", "A web framework"},
            "To install and run Python CLI tools in isolated environments",
            "Python"
            ),
            new QuestionModel(
            "What is Python's 'SQLAlchemy' library used for?",
            new String[]{"Database ORM (Object-Relational Mapping)", "A Python development environment", "A database management system", "A web framework"},
            "Database ORM (Object-Relational Mapping)",
            "Python"
            ),
            new QuestionModel(
            "What is 'Jupyter Notebook' in Python used for?",
            new String[]{"An interactive notebook for data science and research", "A Python development environment", "A database management system", "A web framework"},
            "An interactive notebook for data science and research",
            "Python"
            ),
            new QuestionModel(
            "What is 'Pytest' in Python used for?",
            new String[]{"A testing framework", "A Python development environment", "A database management system", "A web framework"},
            "A testing framework",
            "Python"
            ),
            new QuestionModel(
            "What is 'PyLint' in Python used for?",
            new String[]{"A code quality checker and linter", "A Python development environment", "A database management system", "A web framework"},
            "A code quality checker and linter",
            "Python"
            ),
            new QuestionModel(
            "What is 'Python C API'?",
            new String[]{"An interface for integrating Python with C/C++", "A Python development environment", "A database management system", "A web framework"},
            "An interface for integrating Python with C/C++",
            "Python"
            ),
            new QuestionModel(
            "What is the primary use of Ruby?",
            new String[]{"Web development", "Data analysis", "Game development", "Mobile app development"},
            "Web development",
            "Ruby"
            ),
            new QuestionModel(
            "Which symbol is used to define a comment in Ruby?",
            new String[]{"#", "//", "/*", "--"},
            "#",
            "Ruby"
            ),
            new QuestionModel(
            "In Ruby, how do you define a variable?",
            new String[]{"var x = 5;", "int x = 5;", "$x = 5;", "x = 5;"},
            "x = 5;",
            "Ruby"
            ),
            new QuestionModel(
            "What is the extension for Ruby script files?",
            new String[]{".r", ".rb", ".ru", ".ruby"},
            ".rb",
            "Ruby"
            ),
            new QuestionModel(
            "Which Ruby method is used to output text to the console?",
            new String[]{"puts", "print", "echo", "console.log"},
            "puts",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a class in Ruby?",
            new String[]{"define class", "classdef", "class", "new class"},
            "class",
            "Ruby"
            ),
            new QuestionModel(
            "Which method is used to create a new instance of a class in Ruby?",
            new String[]{"new", "create", "instance", "instantiate"},
            "new",
            "Ruby"
            ),
            new QuestionModel(
            "What does 'IRB' stand for in Ruby?",
            new String[]{"Interactive Ruby", "Integrated Ruby Builder", "Internet Ruby", "Internal Ruby"},
            "Interactive Ruby",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a method in Ruby?",
            new String[]{"function", "def", "method", "define_method"},
            "def",
            "Ruby"
            ),
            new QuestionModel(
            "What is the scope of a local variable in Ruby?",
            new String[]{"Global", "Class", "Instance", "Method"},
            "Method",
            "Ruby"
            ),
            new QuestionModel(
            "Which operator is used for string concatenation in Ruby?",
            new String[]{"+", "&", "||", "concat"},
            "+",
            "Ruby"
            ),
            new QuestionModel(
            "What is the keyword for defining an if statement in Ruby?",
            new String[]{"if", "condition", "check", "when"},
            "if",
            "Ruby"
            ),
            new QuestionModel(
            "Which data type is used to store a sequence of characters in Ruby?",
            new String[]{"int", "float", "string", "array"},
            "string",
            "Ruby"
            ),
            new QuestionModel(
            "What does 'nil' represent in Ruby?",
            new String[]{"Zero", "Nothing", "False", "Undefined"},
            "Nothing",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a constant in Ruby?",
            new String[]{"const", "define_constant", "constant", "Const"},
            "constant",
            "Ruby"
            ),
            new QuestionModel(
            "Which method is used to iterate over an array in Ruby?",
            new String[]{"foreach", "for_each", "each", "iterate"},
            "each",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'attr_accessor' in Ruby classes?",
            new String[]{"Create class methods", "Define attributes", "Access instance variables", "Create constants"},
            "Access instance variables",
            "Ruby"
            ),
            new QuestionModel(
            "Which Ruby operator is used for exponentiation?",
            new String[]{"^", "**", "*", "^="},
            "**",
            "Ruby"
            ),
            new QuestionModel(
            "How do you check the length of an array in Ruby?",
            new String[]{"size", "length", "count", "elements"},
            "length",
            "Ruby"
            ),
            new QuestionModel(
            "What is the symbol for 'not equal' in Ruby?",
            new String[]{"!=", "==", "<>", "><"},
            "!=",
            "Ruby"
            ),
            new QuestionModel(
            "Which method is used to remove the last element from an array in Ruby?",
            new String[]{"pop", "remove_last", "delete_last", "shift"},
            "pop",
            "Ruby"
            ),
            new QuestionModel(
            "What is the Ruby convention for naming constants?",
            new String[]{"camelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "UPPERCASE",
            "Ruby"
            ),
            new QuestionModel(
            "What is a block in Ruby?",
            new String[]{"A comment", "A section of code", "An error message", "A data type"},
            "A section of code",
            "Ruby"
            ),
            new QuestionModel(
            "How do you import external libraries in Ruby?",
            new String[]{"import", "require", "include", "load"},
            "require",
            "Ruby"
            ),
            new QuestionModel(
            "Which operator is used for logical 'OR' in Ruby?",
            new String[]{"&", "&&", "|", "||"},
            "||",
            "Ruby"
            ),
            new QuestionModel(
            "What is the Ruby convention for naming variables?",
            new String[]{"CamelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "snake_case",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a range in Ruby?",
            new String[]{"range", "..", "to", "..="},
            "..",
            "Ruby"
            ),
            new QuestionModel(
            "Which method is used to sort an array in Ruby?",
            new String[]{"order", "sort", "arrange", "shuffle"},
            "sort",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'self' in Ruby?",
            new String[]{"Reference the current instance", "Reference the superclass", "Reference a global variable", "Reference a constant"},
            "Reference the current instance",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a module in Ruby?",
            new String[]{"module", "mod", "create_module", "def_module"},
            "module",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of the 'case' statement in Ruby?",
            new String[]{"Define a class", "Handle exceptions", "Perform pattern matching", "Create an array"},
            "Perform pattern matching",
            "Ruby"
            ),
            new QuestionModel(
            "What is the Ruby convention for naming methods?",
            new String[]{"CamelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "snake_case",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a hash (dictionary) in Ruby?",
            new String[]{"create_hash", "dict", "hash", "Hash.new"},
            "Hash.new",
            "Ruby"
            ),
            new QuestionModel(
            "What is the output of '3.times { |i| puts i }' in Ruby?",
            new String[]{"0 1 2", "1 2 3", "2 4 6", "3 6 9"},
            "0 1 2",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'include' in Ruby classes?",
            new String[]{"Include a file", "Extend class functionality", "Inherit from a superclass", "Import external libraries"},
            "Extend class functionality",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define an instance variable in Ruby?",
            new String[]{"@var", "$var", "var", "@@var"},
            "@var",
            "Ruby"
            ),
            new QuestionModel(
            "What is the Ruby convention for naming instance variables?",
            new String[]{"CamelCase", "snake_case", "UPPERCASE", "PascalCase"},
            "snake_case",
            "Ruby"
            ),
            new QuestionModel(
            "Which method is used to check if a key exists in a hash in Ruby?",
            new String[]{"key_exists?", "has_key?", "contains_key?", "check_key?"},
            "has_key?",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'yield' in Ruby?",
            new String[]{"Stop program execution", "Output a value", "Call a block", "Define a constant"},
            "Call a block",
            "Ruby"
            ),
            new QuestionModel(
            "How do you convert a string to an integer in Ruby?",
            new String[]{"string.to_int", "int(string)", "string_to_integer(string)", "string.to_i"},
            "string.to_i",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'super' in Ruby?",
            new String[]{"Invoke the superclass method", "Define a subclass", "Stop program execution", "Create a superclass"},
            "Invoke the superclass method",
            "Ruby"
            ),
            new QuestionModel(
            "Which method is used to remove an element from an array by value in Ruby?",
            new String[]{"remove", "delete", "erase", "exclude"},
            "delete",
            "Ruby"
            ),
            new QuestionModel(
            "How do you check if an object is of a certain class in Ruby?",
            new String[]{"object_of_class?", "is_a?", "check_class?", "instance_of?"},
            "is_a?",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'break' in Ruby loops?",
            new String[]{"Skip the current iteration", "End the loop", "Resume program execution", "Pause the loop"},
            "End the loop",
            "Ruby"
            ),
            new QuestionModel(
            "How do you concatenate two arrays in Ruby?",
            new String[]{"join", "concat", "merge", "combine"},
            "concat",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'next' in Ruby loops?",
            new String[]{"Skip the current iteration", "End the loop", "Resume program execution", "Pause the loop"},
            "Skip the current iteration",
            "Ruby"
            ),
            new QuestionModel(
            "How do you check if a file exists in Ruby?",
            new String[]{"file_exists?", "exist_file?", "file_exist?", "File.exist?"},
            "File.exist?",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'redo' in Ruby loops?",
            new String[]{"Skip the current iteration", "End the loop", "Retry the current iteration", "Resume program execution"},
            "Retry the current iteration",
            "Ruby"
            ),
            new QuestionModel(
            "How do you convert a string to uppercase in Ruby?",
            new String[]{"to_upper", "upcase", "uppercase", "string.upper"},
            "upcase",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'retry' in Ruby?",
            new String[]{"Skip the current iteration", "End the loop", "Retry the current iteration", "Resume program execution"},
            "Retry the current iteration",
            "Ruby"
            ),
            new QuestionModel(
            "How do you open and read a file in Ruby?",
            new String[]{"open_file", "read_file", "File.read", "IO.open"},
            "File.read",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'ensure' in Ruby exception handling?",
            new String[]{"Handle exceptions", "Define a block", "Always execute code", "Stop program execution"},
            "Always execute code",
            "Ruby"
            ),
            new QuestionModel(
            "How do you raise a custom exception in Ruby?",
            new String[]{"throw", "raise", "exception", "error"},
            "raise",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'rescue' in Ruby exception handling?",
            new String[]{"Throw an exception", "Handle exceptions", "Define a block", "Stop program execution"},
            "Handle exceptions",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a lambda in Ruby?",
            new String[]{"define_lambda", "create_lambda", "lambda", "Lambda.new"},
            "lambda",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'yield' in Ruby with a lambda?",
            new String[]{"Invoke the lambda", "Stop program execution", "Call a block", "Define a constant"},
            "Invoke the lambda",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a symbol in Ruby?",
            new String[]{":symbol", "'symbol'", "symbol()", "Symbol.new"},
            ":symbol",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'gsub' in Ruby?",
            new String[]{"Global substitution in a string", "Substring extraction", "Concatenate two strings", "Convert to uppercase"},
            "Global substitution in a string",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a range in Ruby with exclusive end?",
            new String[]{"..", "...", "to", "range"},
            "...",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'tap' in Ruby?",
            new String[]{"Stop program execution", "Chain methods", "Output a value", "Call a block"},
            "Chain methods",
            "Ruby"
            ),
            new QuestionModel(
            "How do you check if a regular expression matches a string in Ruby?",
            new String[]{"regex_match", "match", "search", "find"},
            "match",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'to_s' in Ruby?",
            new String[]{"Convert to string", "Convert to integer", "Convert to symbol", "Convert to array"},
            "Convert to string",
            "Ruby"
            ),
            new QuestionModel(
            "How do you define a multi-line string (heredoc) in Ruby?",
            new String[]{"multi_line_string", "heredoc", "<<-STRING", "define_string"},
            "<<-STRING",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'freeze' in Ruby?",
            new String[]{"Stop program execution", "Prevent object modification", "Free up memory", "Execute a block"},
            "Prevent object modification",
            "Ruby"
            ),
            new QuestionModel(
            "How do you check if a value is included in an array in Ruby?",
            new String[]{"include?", "contains?", "in_array?", "has_value?"},
            "include?",
            "Ruby"
            ),
            new QuestionModel(
            "What is the purpose of 'module_function' in Ruby modules?",
            new String[]{"Define a constant", "Create a class", "Make methods public", "Limit method accessibility"},
            "Make methods public",
            "Ruby"
            ),
            new QuestionModel(
            "How do you convert a string to a symbol in Ruby?",
            new String[]{"to_symbol", "convert_to_symbol", "Symbol()", ":to_sym"},
            ":to_sym",
            "Ruby"
            ),
            new QuestionModel(
            "What is TypeScript?",
            new String[]{"A superset of JavaScript", "A variant of Python", "A database management system", "A markup language"},
            "A superset of JavaScript",
            "Typescript"
            ),
            new QuestionModel(
            "Which programming language does TypeScript extend?",
            new String[]{"JavaScript", "Python", "Ruby", "Java"},
            "JavaScript",
            "Typescript"
            ),
            new QuestionModel(
            "What is the file extension for TypeScript source files?",
            new String[]{".js", ".ts", ".typescript", ".tsc"},
            ".ts",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript's type system?",
            new String[]{"To catch type-related errors at compile time", "To enhance performance of JavaScript code", "To simplify code syntax", "To support dynamic typing"},
            "To catch type-related errors at compile time",
            "Typescript"
            ),
            new QuestionModel(
            "How do you define a variable with a specific type in TypeScript?",
            new String[]{"Using the 'let' keyword", "Using the 'var' keyword", "Using the 'type' keyword", "Using the 'const' keyword"},
            "Using the 'type' keyword",
            "Typescript"
            ),
            new QuestionModel(
            "Which keyword is used to declare a function with a specific return type in TypeScript?",
            new String[]{"func", "return", "fn", "function"},
            "function",
            "Typescript"
            ),
            new QuestionModel(
            "What is the 'any' type in TypeScript used for?",
            new String[]{"To represent any data type", "To define an array of values", "To specify a specific type", "To indicate an undefined type"},
            "To represent any data type",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript interfaces?",
            new String[]{"To define the structure of an object", "To create loops in code", "To include external libraries", "To write asynchronous code"},
            "To define the structure of an object",
            "Typescript"
            ),
            new QuestionModel(
            "How do you declare an array of numbers in TypeScript?",
            new String[]{"let arr: [];", "let arr: number[];", "let arr: Array;", "let arr: int[];"},
            "let arr: number[];",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'tsconfig.json' file used for?",
            new String[]{"To configure TypeScript compiler settings", "To define CSS styles", "To create HTML templates", "To store API keys"},
            "To configure TypeScript compiler settings",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript decorators?",
            new String[]{"To add metadata to classes and class members", "To create loops in code", "To include external libraries", "To define CSS styles"},
            "To add metadata to classes and class members",
            "Typescript"
            ),
            new QuestionModel(
            "Which keyword is used to indicate that a variable can be assigned a value of 'null' or its declared type?",
            new String[]{"undefined", "nullable", "nullish", "null"},
            "null",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'strict' mode?",
            new String[]{"A compiler option that enforces stricter type checking", "A way to disable type checking", "A tool for debugging", "A JavaScript feature"},
            "A compiler option that enforces stricter type checking",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript generics?",
            new String[]{"To create reusable functions and classes with dynamic types", "To define CSS styles", "To include external libraries", "To write asynchronous code"},
            "To create reusable functions and classes with dynamic types",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'readonly' modifier used for?",
            new String[]{"To make a property or variable immutable", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To make a property or variable immutable",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'as' keyword used for in type assertions?",
            new String[]{"To cast a value to a specified type", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To cast a value to a specified type",
            "Typescript"
            ),
            new QuestionModel(
            "Which TypeScript data type is used to represent a value that may not be present?",
            new String[]{"null", "undefined", "optional", "unknown"},
            "undefined",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript's 'namespace' feature?",
            new String[]{"To group related code into named containers", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To group related code into named containers",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'import' statement used for?",
            new String[]{"To include code from external modules or files", "To define CSS styles", "To create loops in code", "To configure the compiler"},
            "To include code from external modules or files",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'Tuple' type used for?",
            new String[]{"To represent an array with a fixed number of elements", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent an array with a fixed number of elements",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'type assertion' used for?",
            new String[]{"To tell the compiler that a value should be treated as a specific type", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To tell the compiler that a value should be treated as a specific type",
            "Typescript"
            ),
            new QuestionModel(
            "Which TypeScript data type is used to represent a value that can be of multiple types?",
            new String[]{"union", "intersection", "tuple", "array"},
            "union",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'enum' used for?",
            new String[]{"To define a set of named constant values", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To define a set of named constant values",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript's 'never' type?",
            new String[]{"To represent a value that never occurs", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent a value that never occurs",
            "Typescript"
            ),
            new QuestionModel(
            "What does the TypeScript 'extends' keyword signify in the context of generics?",
            new String[]{"To specify a constraint on a generic type parameter", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To specify a constraint on a generic type parameter",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'type alias' used for?",
            new String[]{"To create custom names for existing types", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To create custom names for existing types",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript's 'interface'?",
            new String[]{"To define a contract for objects and classes", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To define a contract for objects and classes",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'async' and 'await' used for?",
            new String[]{"To work with asynchronous code and promises", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To work with asynchronous code and promises",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'never' type used for?",
            new String[]{"To represent a value that never occurs", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent a value that never occurs",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'super' keyword used for?",
            new String[]{"To call a method on the parent class", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To call a method on the parent class",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'unknown' type used for?",
            new String[]{"To represent a value with an unknown type", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent a value with an unknown type",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'namespace' feature used for?",
            new String[]{"To group related code into named containers", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To group related code into named containers",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'constructor' keyword used for?",
            new String[]{"To define a constructor method in a class", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To define a constructor method in a class",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'namespace' feature used for?",
            new String[]{"To group related code into named containers", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To group related code into named containers",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'type assertion' used for?",
            new String[]{"To tell the compiler that a value should be treated as a specific type", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To tell the compiler that a value should be treated as a specific type",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'never' type used for?",
            new String[]{"To represent a value that never occurs", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent a value that never occurs",
            "Typescript"
            ),
            new QuestionModel(
            "What does the TypeScript 'extends' keyword signify in the context of generics?",
            new String[]{"To specify a constraint on a generic type parameter", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To specify a constraint on a generic type parameter",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'type alias' used for?",
            new String[]{"To create custom names for existing types", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To create custom names for existing types",
            "Typescript"
            ),
            new QuestionModel(
            "What is the purpose of TypeScript's 'interface'?",
            new String[]{"To define a contract for objects and classes", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To define a contract for objects and classes",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'async' and 'await' used for?",
            new String[]{"To work with asynchronous code and promises", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To work with asynchronous code and promises",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'never' type used for?",
            new String[]{"To represent a value that never occurs", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent a value that never occurs",
            "Typescript"
            ),
            new QuestionModel(
            "What is the TypeScript 'super' keyword used for?",
            new String[]{"To call a method on the parent class", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To call a method on the parent class",
            "Typescript"
            ),
            new QuestionModel(
            "What is TypeScript's 'unknown' type used for?",
            new String[]{"To represent a value with an unknown type", "To define CSS styles", "To create loops in code", "To include external libraries"},
            "To represent a value with an unknown type",
            "Typescript"
            ),};

        int insertedCount = 0;
        System.out.println("Seeding questions into database..");
        for (QuestionModel q : questions) {
            boolean success = Database.addQuestion(
                    q.category,
                    q.question,
                    q.options,
                    q.answer
            );
            if (success) {
                insertedCount++;
            }
        }

        System.out.println("✅ Seeded " + insertedCount + " questions into multiple categories.");
    }
}
